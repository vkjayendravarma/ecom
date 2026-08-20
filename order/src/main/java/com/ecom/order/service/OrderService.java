package com.ecom.order.service;

import com.ecom.common.dto.CartItemDto;
import com.ecom.common.dto.ErpItemRequestMessage;
import com.ecom.common.dto.ErpItemResponseMessage;
import com.ecom.common.dto.PaymentRequestMessage;
import com.ecom.common.enums.KafkaEvent;
import com.ecom.common.enums.OrderStatus;
import com.ecom.common.enums.PaymentStatus;
import com.ecom.common.exceptions.httpExceptions.NotFoundException;
import com.ecom.order.config.Constants;
import com.ecom.order.dto.OrderStructDto;
import com.ecom.order.entity.Orders;
import com.ecom.order.entity.OrderItems;
import com.ecom.order.mapper.OrderItemsMapper;
import com.ecom.order.mapper.OrderMapper;
import com.ecom.order.repository.OrderItemsRepository;
import com.ecom.order.repository.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

@Service
@Slf4j
public class OrderService {

    @Autowired
    OrderRepository _orderRepository;

    @Autowired
    OrderItemsRepository _orderItemsRepository;

    @Autowired
    ErpService _erpService;

    @Autowired
    PaymentService _paymentService;

    @Autowired
    ExecutorService threadPool;

    @Autowired
    Constants _const;

    @Autowired
    OrderMapper _orderMapper;

    @Autowired
    OrderItemsMapper _orderItemsMapper;

    public void createOrder(String cartId, List<CartItemDto> items) {

        // initiate orders
        List<OrderItems> orderItems = initiateNewOrder(cartId, items);

        // check erp
        orderItems.forEach(item -> {

            threadPool.submit(() -> {
                _erpService.requestErp(cartId, KafkaEvent.valueOf(KafkaEvent.ERP_FREEZE.name()), ErpItemRequestMessage.builder()
                        .orderId(item.getOrders().getId().toString())
                        .orderItemId(item.getId().toString())
                        .productId(item.getProductId())
                        .sku(item.getSku())
                        .quantity(item.getQuantity())
                        .build());
            });
        });
    }

    public OrderStructDto getOrder(String cartId) {
        Future<Optional<Orders>> orderFuture = threadPool.submit(() ->
                _orderRepository.findByCartId(cartId)
        );
        Future<List<OrderItems>> orderItemsFuture = threadPool.submit(() ->
                _orderItemsRepository.findAllByCartId(cartId)
        );

        try {
            Optional<Orders> order = orderFuture.get();


            Orders orders = order.orElseThrow(
                    () -> new NotFoundException("Order not found")
            );
            log.info("order status {}", orders.getOrderStatus() );
            List<OrderItems> orderItems = orderItemsFuture.get();
            return OrderStructDto.builder()
                    .order(_orderMapper.mapTo(orders))
                    .items(
                            orderItems.stream()
                                    .map(_orderItemsMapper::mapTo)
                                    .toList()
                    )
                    .build();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while fetching order data", e);
        } catch (ExecutionException e) {
            throw new RuntimeException("Failed to fetch order data", e);
        } catch (NotFoundException e) {
            throw new NotFoundException(e.getMessage());
        }

    }

    public List<OrderItems> initiateNewOrder(String cartId, List<CartItemDto> items) {

        Orders orders = _orderRepository.save(Orders.builder()
                .cartId(cartId)
                .orderStatus(OrderStatus.INITIATED)
                .build());

        List<OrderItems> orderItems = items.stream()
                .map(item ->
                        OrderItems.builder()
                                .cartId(cartId)
                                .orders(orders)
                                .itemStatus(OrderStatus.INITIATED)
                                .sku(item.getSku())
                                .quantity(item.getQuantity())
                                .productId(item.getProductId())
                                .build())
                .toList();

        _orderItemsRepository.saveAll(orderItems);

        return orderItems;
    }

    public void orderItemUpdate(ErpItemResponseMessage message) {
        switch (message.getResponseStatus()) {
            case ERP_FREEZE_READY -> {
                Optional<OrderItems> orderItems = _orderItemsRepository.findById(UUID.fromString(message.getOrderItemId()));
                if (orderItems.isEmpty()) {
                    throw new NotFoundException("order not found");
                }
                log.info("order current status {} ", orderItems.get().getItemStatus());
                OrderItems orderItem = orderItems.get();
                orderItem.setItemStatus(OrderStatus.PAYMENT_REQUIRED);
                orderItem.setTotalAmount(message.getTotal());
                orderItem.setPrice(message.getPrice());
                orderItem.setTaxAmount(message.getTaxAmount());
                _orderItemsRepository.save(orderItem);

                List<OrderItems> ordersPendingToFreeze = _orderItemsRepository.findAllByOrders_IdAndItemStatus(orderItem.getOrders().getId(), OrderStatus.INITIATED);

                if (ordersPendingToFreeze.isEmpty()) {

                    Future<List<OrderItems>> paymentRequiredFuture = threadPool.submit(() ->
                            _orderItemsRepository.findAllByOrders_IdAndItemStatus(
                                    orderItem.getOrders().getId(),
                                    OrderStatus.PAYMENT_REQUIRED
                            )
                    );

                    Future<Optional<Orders>> orderFuture = threadPool.submit(() ->
                            _orderRepository.findById(orderItem.getOrders().getId())
                    );

                    try {
                        List<OrderItems> paymentRequiredItems = paymentRequiredFuture.get();
                        Optional<Orders> orderQuery = orderFuture.get();

                        if (orderQuery.isEmpty()) {
                            return;
                        }

                        Orders order = orderQuery.get();

                        Double amountToCollect = paymentRequiredItems.stream()
                                .mapToDouble(OrderItems::getTotalAmount)
                                .sum();

                        Double itemsTotal = paymentRequiredItems.stream()
                                .mapToDouble(OrderItems::getPrice)
                                .sum();

                        Double taxTotal = paymentRequiredItems.stream()
                                .mapToDouble(OrderItems::getTaxAmount)
                                .sum();

                        order.setOrderStatus(OrderStatus.PAYMENT_REQUIRED);
                        order.setPrice(itemsTotal);
                        order.setTaxAmount(taxTotal);
                        order.setTotalAmount(amountToCollect);

                        _orderRepository.save(order);

                        log.info("initiated payment for {} of amount {}", order.getId(), amountToCollect);

                        _paymentService.requestPayment(
                                order.getId().toString(),
                                PaymentRequestMessage.builder()
                                        .orderId(order.getId().toString())
                                        .amount(amountToCollect)
                                        .currency(_const.getCURRENCY_CODE())
                                        .event(PaymentStatus.PAYMENT_TO_COLLECT)
                                        .build()
                        );

                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("Interrupted while fetching order data", e);
                    } catch (ExecutionException e) {
                        throw new RuntimeException("Failed to fetch order data", e);
                    }
                }
            }
        }
    }
}

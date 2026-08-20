package com.ecom.order.repository;

import com.ecom.common.enums.OrderStatus;
import com.ecom.order.entity.OrderItems;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OrderItemsRepository extends CrudRepository<OrderItems, UUID> {

    List<OrderItems> findAllByOrders_IdAndItemStatus(UUID orderId, OrderStatus orderStatus);
    List<OrderItems> findAllByCartId(String cartId);

}

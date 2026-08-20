package com.ecom.erp.service;

import com.ecom.common.dto.ErpItemRequestMessage;
import com.ecom.common.dto.ErpItemResponseMessage;
import com.ecom.common.enums.KafkaEvent;
import com.ecom.common.util.KafkaProduceMessage;
import com.ecom.common.util.UUIDUtil;
import com.ecom.erp.config.Constants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ErpService {

    @Autowired
    KafkaProduceMessage kafkaProduceMessage;

    @Autowired
    Constants _const;

    // kafka consumer

    public void erpRequestsHandler(KafkaEvent event, ErpItemRequestMessage message){
        switch (event){
            case ERP_FREEZE -> freezeItems(message);
            case ERP_PAYMENT_FAILED -> release(message);
            case ERP_ITEM_PAID -> confirmOrder(message);
            case ERP_CANCEL_ORDER -> cancelOrder(message);
        }

    }

    public void freezeItems(ErpItemRequestMessage message){
        log.info("freex items now {}", message.getOrderId());
        this.respondToEvent(KafkaEvent.ERP_FREEZE_READY, ErpItemResponseMessage.builder()
                        .orderItemId(message.getOrderItemId())
                        .orderId(message.getOrderId())
                        .sku(message.getSku())
                        .productId(message.getProductId())
                        .quantity(message.getQuantity())
                        .price(50D)
                        .taxAmount(10D)
                        .total(60D)
                        .message("Items frozen for payment")
                        .responseStatus(KafkaEvent.ERP_FREEZE_READY)
                .build());

    }

    public void release(ErpItemRequestMessage message){
        this.respondToEvent(KafkaEvent.ERP_CANCEL_ORDER, ErpItemResponseMessage.builder()
                .orderItemId(message.getOrderItemId())
                .orderId(message.getOrderId())
                .sku(message.getSku())
                .productId(message.getProductId())
                .quantity(message.getQuantity())
                .price(50D)
                .taxAmount(10D)
                .total(60D)
                .message("Items released for payment failed")
                .responseStatus(KafkaEvent.ERP_PAYMENT_FAILED)
                .build());

    }

    public void confirmOrder(ErpItemRequestMessage message){
        this.respondToEvent(KafkaEvent.ERP_ITEM_CONFIRM, ErpItemResponseMessage.builder()
                .orderItemId(message.getOrderItemId())
                .orderId(message.getOrderId())
                .sku(message.getSku())
                .productId(message.getProductId())
                .quantity(message.getQuantity())
                .price(50D)
                .taxAmount(10D)
                .total(60D)
                .message("Items sent for dispatch")
                .responseStatus(KafkaEvent.ERP_ITEM_CONFIRM)
                .build());
    }

    public void cancelOrder(ErpItemRequestMessage message){
        this.respondToEvent(KafkaEvent.ERP_CANCEL_ORDER, ErpItemResponseMessage.builder()
                .orderItemId(message.getOrderItemId())
                .orderId(message.getOrderId())
                .sku(message.getSku())
                .productId(message.getProductId())
                .quantity(message.getQuantity())
                .price(50D)
                .taxAmount(10D)
                .total(60D)
                .message("Items canceled")
                .responseStatus(KafkaEvent.ERP_CANCEL_ORDER)
                .build());
    }

    public void respondToEvent(KafkaEvent event, ErpItemResponseMessage message){
        log.info("respond with {}", event);
        kafkaProduceMessage.send(_const.getERP_REQUEST_KAFKA_TOPIC(), _const.getERP_RESPONSE_KAFKA_PARTITION(), UUIDUtil.generate(), event.name(), message.getOrderId(), message);
    }
}

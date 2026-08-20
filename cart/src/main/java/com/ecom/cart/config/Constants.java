package com.ecom.cart.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Getter
public class Constants {
    @Value("${spring.kafka.order_creation_topic}")
    String CART_TO_ORDER_KAFKA_TOPIC;

    @Value("${spring.kafka.order_new_order_partition}")
    Integer CART_TO_ORDER_NEW_ORDER_KAFKA_PARTITION;

    @Value("${services.urls.orders}")
    String ORDER_SERVICE_URL;
}

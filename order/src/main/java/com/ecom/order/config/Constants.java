package com.ecom.order.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Getter
public class Constants {

    // ORDER
    @Value("${spring.kafka.order_creation_topic}")
    String CART_TO_ORDER_KAFKA_TOPIC;

    @Value("${spring.kafka.order_new_order_partition}")
    Integer CART_TO_ORDER_NEW_ORDER_KAFKA_PARTITION;

    // ERP
    @Value("${spring.kafka.erp_topic}")
    String ERP_REQUEST_KAFKA_TOPIC;

    @Value("${spring.kafka.erp_request_partition}")
    Integer ERP_REQUEST_KAFKA_PARTITION;

    @Value("${spring.kafka.erp_response_partition}")
    Integer ERP_RESPONSE_KAFKA_PARTITION;

    // PAYMENT
    @Value("${spring.kafka.payment_topic}")
    String PAYMENT_REQUEST_KAFKA_TOPIC;

    @Value("${spring.kafka.payment_request_partition}")
    Integer PAYMENT_REQUEST_KAFKA_PARTITION;

    @Value("${spring.kafka.payment_response_partition}")
    Integer PAYMENT_RESPONSE_KAFKA_PARTITION;

    String CURRENCY_CODE = "INR";
}

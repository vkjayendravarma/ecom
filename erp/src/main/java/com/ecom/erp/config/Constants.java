package com.ecom.erp.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Getter
public class Constants {
    @Value("${spring.kafka.erp_topic}")
    String ERP_REQUEST_KAFKA_TOPIC;

    @Value("${spring.kafka.erp_request_partition}")
    Integer ERP_REQUEST_KAFKA_PARTITION;

    @Value("${spring.kafka.erp_response_partition}")
    Integer ERP_RESPONSE_KAFKA_PARTITION;
}

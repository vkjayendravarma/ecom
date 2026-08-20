package com.ecom.erp.consumer;

import com.ecom.common.dto.ErpItemRequestMessage;
import com.ecom.common.enums.KafkaEvent;
import com.ecom.common.model.KafkaMessage;
import com.ecom.erp.service.ErpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@Slf4j
public class ErpRequestsConsumer {
    private final ObjectMapper _objectMapper;

    @Autowired
    ErpService service;

    public ErpRequestsConsumer(ObjectMapper objectMapper) {
        this._objectMapper = objectMapper;
    }

    @KafkaListener(
            groupId = "erp-service",
            topicPartitions = @TopicPartition(topic = "${spring.kafka.erp_topic}",
                    partitions = {"${spring.kafka.erp_request_partition}"
            }
            )
    )
    public void consume(KafkaMessage<ErpItemRequestMessage> message,   Acknowledgment acknowledgment) {

        log.info(
                "Received orders creation event. messageId={}, correlationId={}, eventType {}",
                message.getMessageId(),
                message.getCorrelationId(),
                message.getEventType()
        );

        ErpItemRequestMessage payload = _objectMapper.convertValue(
                message.getPayload(),
                ErpItemRequestMessage.class
        );

        log.info("data {} {} {} {}", payload.getOrderItemId(), payload.getSku(), payload.getProductId(), payload.getQuantity());
        service.erpRequestsHandler(KafkaEvent.valueOf(message.getEventType()), payload);
        acknowledgment.acknowledge();

    }
}

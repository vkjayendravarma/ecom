package com.ecom.order.consumer;

import com.ecom.common.dto.ConvertOrderMessage;
import com.ecom.common.dto.ErpItemResponseMessage;
import com.ecom.common.model.KafkaMessage;
import com.ecom.order.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.util.Objects;

@Component
@Slf4j
public class ErpResponseConsumer {
    private final ObjectMapper _objectMapper;

    @Autowired
    OrderService _orderService;

    public ErpResponseConsumer(ObjectMapper objectMapper) {
        this._objectMapper = objectMapper;
    }

    @KafkaListener(
            groupId = "erp-responses-service",
            topicPartitions = @TopicPartition(topic = "${spring.kafka.erp_topic}",
                    partitions = {"${spring.kafka.erp_response_partition}"})
    )
    public void consume(KafkaMessage<ConvertOrderMessage> message, Acknowledgment acknowledgment ) {

        log.info(
                "Received erp response. messageId={}, correlationId={}, eventType {}",
                message.getMessageId(),
                message.getCorrelationId(),
                message.getEventType()
        );

        ErpItemResponseMessage responseMessage = _objectMapper.convertValue(
                message.getPayload(),
                ErpItemResponseMessage.class
        );

        _orderService.orderItemUpdate(responseMessage);
        acknowledgment.acknowledge();
    }
}

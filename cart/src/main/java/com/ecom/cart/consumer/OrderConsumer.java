package com.ecom.cart.consumer;

import com.ecom.common.dto.ConvertOrderMessage;
import com.ecom.common.enums.KafkaEvent;
import com.ecom.common.model.KafkaMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.util.Objects;

@Component
@Slf4j
public class OrderConsumer {
    private final ObjectMapper objectMapper;

    public OrderConsumer(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @KafkaListener(
            groupId = "order-service",
            topicPartitions = @TopicPartition(topic = "${spring.kafka.order_creation_topic}", partitions = {"${spring.kafka.order_created_partition}"})
    )
    public void consume(KafkaMessage<ConvertOrderMessage> message) {

        log.info(
                "Received order creation event. messageId={}, correlationId={}, eventType {}",
                message.getMessageId(),
                message.getCorrelationId(),
                message.getEventType()
        );

        if (Objects.equals(message.getEventType(), KafkaEvent.NEW_ORDER.name())) {
            ConvertOrderMessage orderMessage = objectMapper.convertValue(
                    message.getPayload(),
                    ConvertOrderMessage.class
            );

            log.info("data {}", orderMessage.getItems().get(0).getSku());
        }
    }
}

package com.ecom.order.consumer;

import com.ecom.common.dto.ConvertOrderMessage;
import com.ecom.common.enums.KafkaEvent;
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
public class OrderRequestConsumer {
    private final ObjectMapper _objectMapper;

    @Autowired
    OrderService _orderService;

    public OrderRequestConsumer(ObjectMapper objectMapper) {
        this._objectMapper = objectMapper;
    }

    @KafkaListener(
            groupId = "orders-service",
            topicPartitions = @TopicPartition(topic = "${spring.kafka.order_creation_topic}", partitions = {"${spring.kafka.order_new_order_partition}"})
    )
    public void consume(KafkaMessage<ConvertOrderMessage> message, Acknowledgment acknowledgment ) {

        log.info(
                "Received orders creation event. messageId={}, correlationId={}, eventType {}",
                message.getMessageId(),
                message.getCorrelationId(),
                message.getEventType()
        );

        if (Objects.equals(message.getEventType(), KafkaEvent.NEW_ORDER.name())) {
            ConvertOrderMessage orderMessage = _objectMapper.convertValue(
                    message.getPayload(),
                    ConvertOrderMessage.class
            );

            _orderService.createOrder(orderMessage.getCartId(), orderMessage.getItems());

            log.info("data {}", orderMessage.getItems().get(0).getSku());
        }

        acknowledgment.acknowledge();
    }
}

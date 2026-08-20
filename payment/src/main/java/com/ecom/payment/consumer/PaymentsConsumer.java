package com.ecom.payment.consumer;

import com.ecom.common.dto.ConvertOrderMessage;
import com.ecom.common.dto.PaymentRequestMessage;
import com.ecom.common.model.KafkaMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@Slf4j
public class PaymentsConsumer {
    private final ObjectMapper _objectMapper;

    public PaymentsConsumer(ObjectMapper objectMapper) {
        this._objectMapper = objectMapper;
    }

    @KafkaListener(
            groupId = "payment-service",
            topicPartitions = @TopicPartition(topic = "${spring.kafka.payment_topic}",
                    partitions = {"${spring.kafka.payment_request_partition}"})
    )
    public void consume(KafkaMessage<ConvertOrderMessage> message, Acknowledgment acknowledgment ) {

        log.info(
                "Received erp response. messageId={}, correlationId={}, eventType {}",
                message.getMessageId(),
                message.getCorrelationId(),
                message.getEventType()
        );

        PaymentRequestMessage responseMessage = _objectMapper.convertValue(
                message.getPayload(),
                PaymentRequestMessage.class
        );

        acknowledgment.acknowledge();
    }
}

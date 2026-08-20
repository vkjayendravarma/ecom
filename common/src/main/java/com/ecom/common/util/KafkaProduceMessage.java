package com.ecom.common.util;

import com.ecom.common.model.KafkaMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class KafkaProduceMessage {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public <T> void send(
            String topic,
            Integer partition,
            String key,
            String eventType,
            String correlationId,
            T payload
    ) {

        KafkaMessage<T> message = KafkaMessage.<T>builder()
                .messageId(UUIDUtil.generate())
                .correlationId(correlationId)
                .eventType(eventType)
                .timestamp(Instant.now().toString())
                .payload(payload)
                .build();

        kafkaTemplate.send(topic, partition, key, message);
    }
}

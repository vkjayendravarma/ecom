package com.ecom.common.model;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class KafkaMessage<T> {
    private String messageId;
    private String correlationId;
    private String eventType;
    private String  timestamp;
    private T payload;
}

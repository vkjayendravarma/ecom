package com.ecom.common.dto;

import com.ecom.common.enums.KafkaEvent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.annotation.JsonSerialize;

@AllArgsConstructor
@NoArgsConstructor
@Data
@JsonSerialize
@Builder
public class ErpItemResponseMessage {
    String orderId;
    String orderItemId;
    Long productId;
    String sku;
    Integer quantity;
    KafkaEvent responseStatus;
    String message;
    Double price;
    Double taxAmount;
    Double total;
}

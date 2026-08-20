package com.ecom.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.annotation.JsonSerialize;

@Builder
@JsonSerialize
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ErpItemRequestMessage {
    String orderId;
    String orderItemId;
    Long productId;
    String sku;
    Integer quantity;
}

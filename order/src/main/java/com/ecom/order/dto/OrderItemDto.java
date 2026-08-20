package com.ecom.order.dto;

import com.ecom.common.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.annotation.JsonSerialize;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@JsonSerialize
public class OrderItemDto {
    private UUID id;
    private OrderStatus itemStatus;
    private String paymentId;
    private String cartId;
    private Long productId;
    private String sku;
    private Integer quantity;
    private Double price;
    private Double taxAmount;
    private Double totalAmount;
}

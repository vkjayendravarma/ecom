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
public class OrderDto {
    private UUID id;
    private String cartId;
    private OrderStatus orderStatus;
    private String paymentId;
    private Double price;
    private Double taxAmount;
    private Double totalAmount;
}

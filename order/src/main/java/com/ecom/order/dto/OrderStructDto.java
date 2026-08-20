package com.ecom.order.dto;

import com.ecom.order.entity.OrderItems;
import com.ecom.order.entity.Orders;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.annotation.JsonSerialize;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonSerialize
public class OrderStructDto {
    OrderDto order;
    List<OrderItemDto> items;
}

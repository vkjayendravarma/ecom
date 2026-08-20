package com.ecom.common.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import tools.jackson.databind.annotation.JsonSerialize;


@Data
@JsonSerialize
public class CartItemDto {
    Long id;

    @NotNull(message = "product id cannot be empty")
    @Positive(message = "Product id cannot be negative")
    private Long productId;

    @NotBlank(message = "SKU cannot be empty")
    private String sku;

    @NotNull(message = "Quantity cannot be empty")
    @Positive(message = "Quantity cannot be negative")
    private Integer quantity;
}

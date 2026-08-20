package com.ecom.cart.dto;

import lombok.Builder;
import lombok.Data;
import tools.jackson.databind.annotation.JsonSerialize;

@Data
@Builder
@JsonSerialize
public class CartModifyResponseDto {

    String cartId;
    String message;
}

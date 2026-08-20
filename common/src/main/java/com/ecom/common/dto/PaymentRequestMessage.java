package com.ecom.common.dto;

import com.ecom.common.enums.PaymentStatus;
import lombok.*;
import tools.jackson.databind.annotation.JsonSerialize;

@Builder
@JsonSerialize
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
public class PaymentRequestMessage {
    String orderId;
    Double amount;
    String currency;
    String userEmailId;
    String userPhoneNumber;
    PaymentStatus event;
}

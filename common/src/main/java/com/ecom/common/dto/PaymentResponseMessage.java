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
@Setter
public class PaymentResponseMessage {
    String orderId;
    String paymentId;
    Double amount;
    String currency;
    String userEmailId;
    String userPhoneNumber;
    PaymentStatus event;
}

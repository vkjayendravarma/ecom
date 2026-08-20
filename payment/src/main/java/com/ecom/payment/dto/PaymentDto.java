package com.ecom.payment.dto;

import com.ecom.common.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class PaymentDto {
    String paymentId;
    String orderId;
    PaymentStatus paymentStatus = PaymentStatus.PAYMENT_INITIATED;
    Double amount;
    String currency;
    String userEmailId;
    String userPhoneNumber;
}

package com.ecom.payment.entity;

import com.ecom.common.enums.OrderStatus;
import com.ecom.common.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String orderId;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private PaymentStatus paymentStatus = PaymentStatus.PAYMENT_INITIATED;

    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false)
    private String currency;

    private String userEmailId;
    private String userPhoneNumber;
}

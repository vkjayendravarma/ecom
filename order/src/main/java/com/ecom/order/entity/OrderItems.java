package com.ecom.order.entity;


import com.ecom.common.enums.OrderStatus;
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
@Table(name = "order_items")
public class OrderItems {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private Orders orders;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus itemStatus = OrderStatus.INITIATED;

    private String paymentId;

    @Column(nullable = false)
    private String cartId;

    @Column(nullable = false )
    private Long productId;

    @Column(nullable = false)
    private String sku;

    @Column(nullable = false)
    private Integer quantity;

    private Double price;
    private Double taxAmount;
    private Double totalAmount;
}

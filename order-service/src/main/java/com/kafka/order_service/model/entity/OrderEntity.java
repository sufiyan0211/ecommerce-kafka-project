package com.kafka.order_service.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    private String customerId;
    private String productId;
    private Integer quantity;
    private BigDecimal amount;
    private String status; // PENDING, CONFIRMED, CANCELLED


    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}

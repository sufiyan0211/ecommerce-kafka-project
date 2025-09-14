package com.kafka.order_service.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderEvent {

    private String EventType; // ORDER_PLACED, ORDER_CONFIRMED, ORDER_CANCELLED
    private Long orderId;

    private String customerId;
    private String productId;
    private Integer quantity;
    private BigDecimal amount;
    private LocalDateTime createdAt = LocalDateTime.now();
}
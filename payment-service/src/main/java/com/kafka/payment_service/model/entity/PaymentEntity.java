package com.kafka.payment_service.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Data
public class PaymentEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long paymentId;
  private Long orderId;
  private String customerId;
  private BigDecimal amount;
  private String status; // PROCESSING, SUCCESS, FAILED
  private String paymentMethod;
  private String transactionId;
  private LocalDateTime processedAt;
}

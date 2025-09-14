package com.kafka.payment_service.service;

import com.kafka.payment_service.model.dto.OrderEvent;
import com.kafka.payment_service.model.dto.PaymentEvent;
import com.kafka.payment_service.model.entity.PaymentEntity;
import com.kafka.payment_service.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {
  private final PaymentRepository paymentRepository;
  private final EventPublishingService eventPublishingService;


  @KafkaListener(topics = "order-events", groupId = "payment-service-group")
  @Transactional
  public void handleOrderEvent(OrderEvent orderEvent) {
    log.info("Received order event: {}", orderEvent.getEventType());

    if ("ORDER_PLACED".equals(orderEvent.getEventType())) {


      PaymentEntity payment = processPayment(orderEvent);

      PaymentEvent paymentEvent = PaymentEvent.builder()
        .paymentId(payment.getPaymentId())
        .EventType(payment.getStatus().equals("SUCCESS") ? "PAYMENT_SUCCESS" : "PAYMENT_FAILED")
        .createdAt(LocalDateTime.now())
        .build();

      eventPublishingService.publishPaymentEvent(paymentEvent);

    }
  }

  private PaymentEntity processPayment(OrderEvent orderEvent) {
    // Simulate payment processing logic
    PaymentEntity payment = new PaymentEntity();
    payment.setOrderId(orderEvent.getOrderId());
    payment.setCustomerId(orderEvent.getCustomerId());
    payment.setAmount(orderEvent.getAmount());
    payment.setPaymentMethod("CREDIT_CARD");
    payment.setTransactionId(UUID.randomUUID().toString());

    // Simulate processing time and success/failure
    boolean paymentSuccess = Math.random() > 0.1; // 90% success rate
    payment.setStatus(paymentSuccess ? "SUCCESS" : "FAILED");
    payment.setProcessedAt(LocalDateTime.now());

    return paymentRepository.save(payment);
  }
}

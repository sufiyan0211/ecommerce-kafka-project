package com.kafka.payment_service.service;

import com.kafka.payment_service.model.dto.PaymentEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventPublishingService {

  private final KafkaTemplate<String, Object> kafkaTemplate;
  private static final String PAYMENT_EVENTS_TOPIC = "payment-events";

  @Async("kafkaEventExecutor")
  public void publishPaymentEvent(PaymentEvent event) {
    try {
      CompletableFuture<SendResult<String, Object>> future =
        kafkaTemplate.send(PAYMENT_EVENTS_TOPIC, event.getPaymentId().toString(), event);

      future.thenAccept(result -> {
        log.info("Event published successfully. type={}, offset={}, topic={}, partition={}, timestamp={}",
          event.getEventType(),
          result.getRecordMetadata().offset(),
          result.getRecordMetadata().topic(),
          result.getRecordMetadata().partition(),
          result.getRecordMetadata().timestamp());
      }).exceptionally(ex -> {
        handleKafkaFailure(event, ex);
        return null;
      });
    } catch (Exception ex) {
      handleKafkaFailure(event, ex);
    }
  }

  private void handleKafkaFailure(PaymentEvent event, Throwable ex) {
    log.error("Failed to publish event: {}, orderId: {}", ex.getMessage(), event.getPaymentId(), ex);
    // Optionally, implement fallback logic here (e.g., save to DB, retry, etc.)
  }
}

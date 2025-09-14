package com.kafka.payment_service.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;

@Configuration
@EnableKafka
public class KafkaConfig {
  // That's it! Spring Boot will auto-configure everything from application.yml
  // KafkaTemplate<String, Object> will be automatically available
}


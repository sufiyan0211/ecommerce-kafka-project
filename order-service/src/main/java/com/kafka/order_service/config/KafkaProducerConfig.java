package com.kafka.order_service.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;

@Configuration
@EnableKafka
public class KafkaProducerConfig {
    // That's it! Spring Boot will auto-configure everything from application.yml
    // KafkaTemplate<String, Object> will be automatically available
}

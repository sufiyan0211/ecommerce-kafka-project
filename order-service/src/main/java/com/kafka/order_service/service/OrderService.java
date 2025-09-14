package com.kafka.order_service.service;

import com.kafka.order_service.model.dto.OrderEvent;
import com.kafka.order_service.model.entity.OrderEntity;
import com.kafka.order_service.model.request.OrderRequest;
import com.kafka.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final EventPublishingService eventPublishingService;

    public OrderEntity createOrder(OrderRequest orderRequest) {

        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setCustomerId(orderRequest.getCustomerId());
        orderEntity.setProductId(orderRequest.getProductId());
        orderEntity.setQuantity(orderRequest.getQuantity());
        orderEntity.setAmount(orderRequest.getAmount());

        orderEntity.setStatus("PENDING");
        orderEntity.setCreatedAt(LocalDateTime.now());
        OrderEntity savedOrder = orderRepository.save(orderEntity);

        log.info("Order saved in the database with ID: {}", savedOrder.getOrderId());

        // Create order event
        OrderEvent orderEvent = new OrderEvent(
                "ORDER_PLACED",
                savedOrder.getOrderId(),
                savedOrder.getCustomerId(),
                savedOrder.getProductId(),
                savedOrder.getQuantity(),
                savedOrder.getAmount(),
                LocalDateTime.now()
        );

        // Publish event using CompletableFuture
        eventPublishingService.publishEvent(orderEvent);
        log.info("Order created: {}", savedOrder.getOrderId());

        return savedOrder;
    }
}

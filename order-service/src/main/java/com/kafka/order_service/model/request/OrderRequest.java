package com.kafka.order_service.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class OrderRequest {
    private String customerId;
    private String productId;
    private Integer quantity;
    private BigDecimal amount;
}

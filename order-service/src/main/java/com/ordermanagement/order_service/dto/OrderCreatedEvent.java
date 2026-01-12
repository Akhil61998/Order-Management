package com.ordermanagement.order_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class OrderCreatedEvent {

    private Long orderId;
    private String userEmail;
    private Double amount;
    private LocalDateTime createdAt;
}
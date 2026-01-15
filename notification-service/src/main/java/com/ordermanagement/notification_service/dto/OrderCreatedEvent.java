package com.ordermanagement.notification_service.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@RequiredArgsConstructor
public class OrderCreatedEvent {

    private Long orderId;
    private String userEmail;
    private Double amount;
    private LocalDateTime createdAt;
}

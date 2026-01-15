package com.ordermanagement.payment_service.dto;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Data
public class OrderEvent {

    private Long orderId;
    private String userEmail;
    private Double amount;
    private String status;

}

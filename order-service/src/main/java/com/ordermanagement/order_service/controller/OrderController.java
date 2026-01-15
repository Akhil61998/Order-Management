package com.ordermanagement.order_service.controller;


import com.ordermanagement.order_service.entity.Order;
import com.ordermanagement.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PreAuthorize("hasAuthority('USER')")
    @PostMapping("/orders")
    public ResponseEntity<String> createOrder(
            @RequestBody Order order,
            Authentication authentication) {

        String response = service.createOrder(order, authentication);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
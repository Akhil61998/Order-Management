package com.ordermanagement.order_service.service;

import com.ordermanagement.order_service.dto.OrderCreatedEvent;
import com.ordermanagement.order_service.entity.Order;
import com.ordermanagement.order_service.producer.OrderEventProducer;
import com.ordermanagement.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderEventProducer eventProducer;


    public String createOrder(Order order , Authentication authentication){

        try {
            if (!order.getProduct().equalsIgnoreCase("") && order.getProduct() != null) {
                order.setUserEmail(authentication.getName());
                order.setStatus("Created");
                order.setCreatedAt(LocalDateTime.now());
                Order savedOrder = orderRepository.save(order);
                OrderCreatedEvent event = new OrderCreatedEvent(savedOrder.getId(), savedOrder.getUserEmail(), savedOrder.getAmount(), savedOrder.getCreatedAt());
                eventProducer.produce(event);
                return "Order is created with OrderId: " + savedOrder.getId();
            }
            else{
                return "Please choose the product";
            }

        }catch (Exception e){
            throw new RuntimeException("Internal Server Error");
        }

    }

}

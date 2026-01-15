package com.ordermanagement.notification_service.consumer;

import com.ordermanagement.notification_service.dto.OrderCreatedEvent;
import com.ordermanagement.notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderEventConsumer {

    private final NotificationService notificationService;

    @KafkaListener(topics = "payment-events", groupId = "notification-group")
    public void consume(String message){
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            OrderCreatedEvent event=objectMapper.readValue(message, OrderCreatedEvent.class);

            log.info("Received order-created event for orderId={}", event.getOrderId());

            notificationService.sendEmail(String.valueOf(event.getOrderId()));
            notificationService.sendSMS(String.valueOf(event.getOrderId()));
            notificationService.auditLog(String.valueOf(event.getOrderId()));

        }catch (Exception e){
            throw new RuntimeException();
        }
    }
}

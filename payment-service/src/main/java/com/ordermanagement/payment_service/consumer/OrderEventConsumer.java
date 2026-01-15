package com.ordermanagement.payment_service.consumer;

import com.ordermanagement.payment_service.dto.OrderEvent;
import com.ordermanagement.payment_service.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderEventConsumer {

    private final PaymentService paymentService;

    @KafkaListener(topics = "order-created",groupId = "payment-group",containerFactory = "kafkaListenerContainerFactory")
    public void processPayment(String message){

        ObjectMapper objectMapper= new ObjectMapper();

        OrderEvent orderEvent=objectMapper.readValue(message,OrderEvent.class);

        paymentService.processPayment(orderEvent);



    }
}

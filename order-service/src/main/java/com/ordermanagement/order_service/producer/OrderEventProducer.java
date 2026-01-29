package com.ordermanagement.order_service.producer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ordermanagement.order_service.dto.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class OrderEventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    private final ObjectMapper objectMapper;

    public void produce(OrderCreatedEvent event) throws JsonProcessingException {
        String json =objectMapper.writeValueAsString(event);

        kafkaTemplate.send("order-created", event.getOrderId().toString(),json);

    }
}

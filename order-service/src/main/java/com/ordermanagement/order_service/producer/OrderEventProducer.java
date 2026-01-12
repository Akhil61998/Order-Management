package com.ordermanagement.order_service.producer;

import com.ordermanagement.order_service.dto.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class OrderEventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    private final ObjectMapper objectMapper;

    public void produce(OrderCreatedEvent event){
        String json =objectMapper.writeValueAsString(event);

        kafkaTemplate.send("order-created", event.getOrderId().toString(),json);

    }
}

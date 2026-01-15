package com.ordermanagement.payment_service.service;

import com.ordermanagement.payment_service.dto.OrderEvent;
import com.ordermanagement.payment_service.entity.Payment;
import com.ordermanagement.payment_service.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final KafkaTemplate<String,String> kafkaTemplate;

    public void processPayment(OrderEvent orderEvent){

        Payment payment=new Payment();

        payment.setUserEmail(orderEvent.getUserEmail());
        payment.setAmount(orderEvent.getAmount());
        payment.setOrderId(orderEvent.getOrderId());
        payment.setStatus("Success");

        paymentRepository.save(payment);

        ObjectMapper objectMapper = new ObjectMapper();
        String json =objectMapper.writeValueAsString(payment);

        kafkaTemplate.send("payment-events" ,json);

    }


}

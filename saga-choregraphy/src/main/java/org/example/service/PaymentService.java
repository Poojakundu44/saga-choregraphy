package org.example.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.events.PaymentCompleted;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;


    public PaymentService(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }


    public void processPayment(String orderId , double amount){
        try {
            PaymentCompleted paymentCompleted = new PaymentCompleted(orderId , true);
            String payload = objectMapper.writeValueAsString(paymentCompleted);
            kafkaTemplate.send("payments.completed" , orderId , payload);
        }
        catch (Exception e) {
            throw new RuntimeException( " Error publishing payment event");
        }

    }
}

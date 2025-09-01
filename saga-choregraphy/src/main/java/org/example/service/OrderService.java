package org.example.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.events.OrderCreated;
import org.example.saga.SagaState;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.UUID;

@Service
public class OrderService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public OrderService(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }


    public String createOrder(double amount){
        String orderId = UUID.randomUUID().toString();
        try {
            OrderCreated orderCreated = new OrderCreated(orderId ,amount);
            String payload = objectMapper.writeValueAsString(orderCreated);
            kafkaTemplate.send("order.created" ,orderId ,payload);
        }
        catch (Exception e){
            throw new RuntimeException("Error publishing order event" , e);
        }
        return orderId;
    }
}

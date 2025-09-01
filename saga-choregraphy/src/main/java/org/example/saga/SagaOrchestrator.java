package org.example.saga;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.protocol.types.Field;
import org.example.events.OrderCreated;
import org.example.events.PaymentCompleted;
import org.example.service.PaymentService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;


@Component
public class SagaOrchestrator {

    private final PaymentService paymentService;
    private final SagaStateRepository sagaStateRepository;
    private final ObjectMapper objectMapper;

    public SagaOrchestrator(PaymentService paymentService, SagaStateRepository sagaStateRepository, ObjectMapper objectMapper) {
        this.paymentService = paymentService;
        this.sagaStateRepository = sagaStateRepository;
        this.objectMapper = objectMapper;
    }


    @KafkaListener(topics = "order.created" , groupId = "saga-orchestrator")
    @Transactional
    public void handleOrderCreated(ConsumerRecord<String , String > record) throws Exception {
        OrderCreated event = objectMapper.readValue(record.value() , OrderCreated.class);
        SagaState sagaState = new SagaState(event.getOrderId() , "Payment Pending");
        sagaStateRepository.save(sagaState);
        paymentService.processPayment(event.getOrderId() , event.getAmount());
    }


    @KafkaListener(topics = "payments.completed" , groupId = "saga-orchestrator")
    @Transactional
    public void handlePaymentCompleted(ConsumerRecord<String , String > record) throws Exception {
        PaymentCompleted paymentCompleted = objectMapper.readValue(record.value() , PaymentCompleted.class);
        SagaState sagaState = sagaStateRepository.findByOrderId(paymentCompleted.getOrderId());

        if (sagaState != null){
            sagaState.setStatus("Completed");
            sagaStateRepository.save(sagaState);
        }
    }
}

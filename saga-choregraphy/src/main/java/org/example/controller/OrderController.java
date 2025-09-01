package org.example.controller;


import org.apache.coyote.Response;
import org.example.saga.SagaState;
import org.example.saga.SagaStateRepository;
import org.example.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("orders")
public class OrderController {


    private final OrderService orderService;
    private final SagaStateRepository sagaRepo;


    public OrderController(OrderService orderService, SagaStateRepository sagaRepo) {
        this.orderService = orderService;
        this.sagaRepo = sagaRepo;
    }


    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody double amount){
        String orderId = orderService.createOrder(amount);
        return ResponseEntity.ok("Order created with ID: " + orderId);
    }

    @GetMapping("{orderId}/status")
    public ResponseEntity<String> getOrderStatus(@PathVariable String orderId){
        SagaState sagaState = sagaRepo.findByOrderId(orderId);
        if( sagaState ==null){
            return ResponseEntity.notFound().build();

        }
        return ResponseEntity.ok("Order " + orderId + " status: " + sagaState.getStatus());

    }

}

package com.order.service.order_service.controller;

import  com.order.service.order_service.kafka.OrderProducer;
import  com.order.service.order_service.model.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer producer;

    public OrderController(OrderProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public ResponseEntity<String> placeOrder(@RequestBody Order order) {
        producer.sendOrder(order);
        return ResponseEntity.ok("🛒 Order placed: " + order.getOrderId());
    }
}


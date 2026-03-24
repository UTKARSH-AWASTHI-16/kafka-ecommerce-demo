package com.ecommerce.controller;

import com.ecommerce.dto.OrderEvent;
import com.ecommerce.producer.OrderProducer;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer producer;

    public OrderController(OrderProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public String createOrder() {
        OrderEvent event = new OrderEvent(UUID.randomUUID().toString(), "CREATED", 100);
        producer.publishOrder(event);
        return "Order Sent to Kafka";
    }
}

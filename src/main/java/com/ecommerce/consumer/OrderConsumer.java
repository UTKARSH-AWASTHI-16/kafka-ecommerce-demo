package com.ecommerce.consumer;

import com.ecommerce.dto.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    @KafkaListener(topics = "order-topic", groupId = "demo-group")
    public void consume(OrderEvent event) {
        System.out.println("Received Order: " + event.getOrderId());
    }
}

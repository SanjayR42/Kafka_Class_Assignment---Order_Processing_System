package com.example.orderprocessingservice.consumer;

import com.example.orderprocessingservice.model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumerService {

    @KafkaListener(topics = "order-topic", groupId = "order-processing-group")
    public void consumeOrder(Order order) {
        System.out.println("Received Order: " + order);
        // Further processing logic here
    }
}

package com.demo.consumer.demo_consumer.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MessageListener {
    @KafkaListener(topics="springboot-topic", groupId="demo-consumer-id")
    public void listen(String message){
        System.out.println("Received Message "+message);
    }
}

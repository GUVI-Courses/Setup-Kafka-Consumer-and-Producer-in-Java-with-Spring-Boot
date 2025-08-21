package com.demo.producer.demo_producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaProducerController {
    @Autowired
    private KafkaProducerService producerService;

    @PostMapping("/publish")
    public ResponseEntity<String> publish(@RequestParam String message){
        producerService.sendMessage(message);
        return ResponseEntity.ok("Message sent to kafka");
    }
}

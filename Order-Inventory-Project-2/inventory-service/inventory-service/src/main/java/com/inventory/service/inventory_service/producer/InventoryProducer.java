package com.inventory.service.inventory_service.producer;

import com.inventory.service.inventory_service.model.InventoryUpdate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class InventoryProducer {

    @Value("${kafka.inventory.topic}")
    private String inventoryTopic;

    private final KafkaTemplate<String, InventoryUpdate> kafkaTemplate;

    public InventoryProducer(KafkaTemplate<String, InventoryUpdate> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendInventoryUpdate(InventoryUpdate update) {
        kafkaTemplate.send(inventoryTopic, update.getOrderId(), update);
        System.out.println("✅ Sent inventory update for order: " + update.getOrderId());
    }
}


package com.inventory.service.inventory_service.consumer;


import com.inventory.service.inventory_service.model.Order;
import com.inventory.service.inventory_service.model.InventoryUpdate;
import com.inventory.service.inventory_service.producer.InventoryProducer;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class OrderConsumer {

    private final InventoryProducer inventoryProducer;

    // Mock inventory (productId -> stock count)
    private final Map<String, Integer> stock = new HashMap<>();

    public OrderConsumer(InventoryProducer inventoryProducer) {
        this.inventoryProducer = inventoryProducer;
        stock.put("PROD10", 5); // initialize with stock
        stock.put("PROD20", 3);
    }

    @KafkaListener(topics = "${kafka.order.topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeOrder(Order order) {
        System.out.println("📦 Received order: " + order.getOrderId());

        boolean inStock = stock.getOrDefault(order.getProductId(), 0) >= order.getQuantity();

        if (inStock) {
            // Deduct stock
            stock.put(order.getProductId(), stock.get(order.getProductId()) - order.getQuantity());
        }

        InventoryUpdate update = new InventoryUpdate(
                order.getOrderId(),
                order.getProductId(),
                inStock
        );

        inventoryProducer.sendInventoryUpdate(update);
    }
}


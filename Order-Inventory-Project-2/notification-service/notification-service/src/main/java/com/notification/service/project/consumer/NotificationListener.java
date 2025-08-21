package com.notification.service.project.consumer;

import com.notification.service.project.model.InventoryUpdate;
import com.notification.service.project.model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationListener {

    @KafkaListener(topics="${kafka.order.topic}", groupId="notification-order-group", containerFactory = "orderKafkaListenerContainerFactory")
    public void consumeOrder(Order order){
        System.out.println("Notification: Order received - Order ID - "+order.getOrderId());
    }

    @KafkaListener(topics="${kafka.inventory.topic}", groupId="notification-inventory-group", containerFactory = "inventoryKafkaListenerContainerFactory")
    public void consumerInventoryUpdate(InventoryUpdate update){
        String message = update.isInStock()?"Order"+update.getOrderId()+"is in stock and will be processed"
                :"Order"+update.getOrderId()+"failed due to out of stock";
        System.out.println("Notification"+message);
    }
}

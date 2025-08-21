package com.notification.service.project.config;

import com.notification.service.project.model.InventoryUpdate;
import com.notification.service.project.model.Order;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaConsumerConfig {

    @Bean
    public ConsumerFactory<String, Order> orderConsumerFactory(){
        JsonDeserializer<Order> deserializer = new JsonDeserializer<>(Order.class,false);
        deserializer.addTrustedPackages("*");

        Map<String,Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,"localhost:9092");
        props.put(ConsumerConfig.GROUP_ID_CONFIG,"notification-group");
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,"earliest");
        return new DefaultKafkaConsumerFactory<>(props, new StringDeserializer(), deserializer);

    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String,Order> orderKafkaListenerContainerFactory(){
        ConcurrentKafkaListenerContainerFactory<String,Order> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(orderConsumerFactory());
        return factory;
    }

    @Bean
    public ConsumerFactory<String, InventoryUpdate> inventoryUpdateConsumerFactory(){
            JsonDeserializer<InventoryUpdate> deserializer = new JsonDeserializer<>(InventoryUpdate.class,false);
            deserializer.addTrustedPackages("*");
            Map<String,Object> props = new HashMap<>();
            props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,"localhost:9092");
            props.put(ConsumerConfig.GROUP_ID_CONFIG,"notification-group");
            props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,"earliest");
            return new DefaultKafkaConsumerFactory<>(props,new StringDeserializer(),deserializer);

    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String,InventoryUpdate> inventoryKafkaListenerContainerFactory(){
        ConcurrentKafkaListenerContainerFactory<String,InventoryUpdate> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(inventoryUpdateConsumerFactory());

        return factory;
    }



}

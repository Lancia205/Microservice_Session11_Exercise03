package com.example.inventoryservice.consumer;

import com.example.inventoryservice.event.OrderEvent;
import com.example.inventoryservice.service.InventoryService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer {

    private final InventoryService inventoryService;

    public OrderEventConsumer(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @KafkaListener(topics = "medicine-stock-events")
    public void consume(OrderEvent event) {
        System.out.println("Nhan su kien don hang tu Kafka:");
        System.out.println("Order ID: " + event.getOrderId());
        System.out.println("Medicine ID: " + event.getMedicineId());
        System.out.println("Quantity: " + event.getQuantity());

        inventoryService.processOrder(event);
    }
}


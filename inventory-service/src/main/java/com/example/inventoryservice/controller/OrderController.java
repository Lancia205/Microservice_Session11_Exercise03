package com.example.inventoryservice.controller;

import com.example.inventoryservice.entity.MedicineOrder;
import com.example.inventoryservice.repository.MedicineOrderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final MedicineOrderRepository orderRepository;

    public OrderController(MedicineOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping
    public List<MedicineOrder> getAllOrders() {
        return orderRepository.findAll();
    }
}

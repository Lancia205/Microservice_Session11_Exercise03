package com.example.inventoryservice.service;

import com.example.inventoryservice.entity.Medicine;
import com.example.inventoryservice.entity.MedicineOrder;
import com.example.inventoryservice.event.OrderEvent;
import com.example.inventoryservice.repository.MedicineOrderRepository;
import com.example.inventoryservice.repository.MedicineRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryService {

    private final MedicineRepository medicineRepository;
    private final MedicineOrderRepository orderRepository;

    public InventoryService(
            MedicineRepository medicineRepository,
            MedicineOrderRepository orderRepository) {
        this.medicineRepository = medicineRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public void processOrder(OrderEvent event) {

        // 1. Kiem tra don hang da xu ly chua
        if (orderRepository.existsById(event.getOrderId())) {
            System.out.println("Don hang da duoc xu ly: " + event.getOrderId());
            return;
        }

        // 2. Tim thuoc
        Medicine medicine = medicineRepository.findById(event.getMedicineId())
                .orElseThrow(() ->
                        new RuntimeException("Khong tim thay thuoc: " + event.getMedicineId()));

        // 3. Kiem tra so luong
        if (event.getQuantity() <= 0) {
            throw new RuntimeException("So luong dat hang khong hop le");
        }

        if (medicine.getStock() < event.getQuantity()) {
            throw new RuntimeException("Khong du so luong thuoc trong kho");
        }

        // 4. Tru ton kho
        medicine.setStock(medicine.getStock() - event.getQuantity());
        medicineRepository.save(medicine);

        // 5. Luu don hang
        MedicineOrder order = new MedicineOrder(
                event.getOrderId(),
                event.getMedicineId(),
                event.getQuantity(),
                event.getTimestamp()
        );

        orderRepository.save(order);

        System.out.println("Da cap nhat kho cho don hang: " + event.getOrderId());
        System.out.println("So luong ton kho con lai: " + medicine.getStock());
    }
}


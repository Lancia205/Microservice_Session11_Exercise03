package com.example.inventoryservice.controller;

import com.example.inventoryservice.entity.Medicine;
import com.example.inventoryservice.repository.MedicineRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final MedicineRepository medicineRepository;

    public InventoryController(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    @GetMapping("/{medicineId}")
    public Medicine getInventory(@PathVariable String medicineId) {
        return medicineRepository.findById(medicineId)
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy thuốc: " + medicineId));
    }
}

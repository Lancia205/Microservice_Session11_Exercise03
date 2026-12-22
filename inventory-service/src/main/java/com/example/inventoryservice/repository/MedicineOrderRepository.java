package com.example.inventoryservice.repository;

import com.example.inventoryservice.entity.MedicineOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicineOrderRepository extends JpaRepository<MedicineOrder, String> {
}

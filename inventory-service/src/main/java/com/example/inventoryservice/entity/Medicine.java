package com.example.inventoryservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "medicines")
public class Medicine {

    @Id
    @Column(name = "medicine_id")
    private String medicineId;

    private int stock;

    public Medicine() {
    }

    public Medicine(String medicineId, int stock) {
        this.medicineId = medicineId;
        this.stock = stock;
    }

    public String getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(String medicineId) {
        this.medicineId = medicineId;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}


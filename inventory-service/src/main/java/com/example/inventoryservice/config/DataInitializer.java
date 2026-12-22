package com.example.inventoryservice.config;

import com.example.inventoryservice.entity.Medicine;
import com.example.inventoryservice.repository.MedicineRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(MedicineRepository medicineRepository) {
        return args -> {
            if (!medicineRepository.existsById("MED001")) {
                medicineRepository.save(new Medicine("MED001", 100));
                System.out.println("Da khoi tao thuoc MED001 voi ton kho 100");
            }
        };
    }
}

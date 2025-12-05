package com.pharmacy.app;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.pharmacy.app.models.Medicine;
import com.pharmacy.app.repositories.MedicineRepository;

@SpringBootApplication
public class Application {
  public static void main(String[] args) {
    SpringApplication.run(Application.class, args);
  }

  // Seed some medicines for demo
  @Bean
  CommandLineRunner initData(MedicineRepository medicineRepository) {
    return args -> {
      medicineRepository.save(new Medicine(null, "Парацетамол 500mg", "Обезболивающее и жаропонижающее", 120, "Обезболивающие", 50));
      medicineRepository.save(new Medicine(null, "Ибупрофен 200mg", "Противовоспалительное средство", 150, "Обезболивающие", 40));
      medicineRepository.save(new Medicine(null, "Витамин C 1000mg", "Витаминный комплекс", 300, "Витамины", 25));
    };
  }
}

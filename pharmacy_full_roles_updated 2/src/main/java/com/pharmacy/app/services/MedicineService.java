package com.pharmacy.app.services;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.pharmacy.app.repositories.MedicineRepository;
import com.pharmacy.app.models.Medicine;
import java.util.List;

@Service
public class MedicineService {
    @Autowired private MedicineRepository medicineRepository;

    public List<Medicine> listAll() { return medicineRepository.findAll(); }
    public Medicine findById(Long id) { return medicineRepository.findById(id).orElse(null); }

    public Medicine save(Medicine m) { return medicineRepository.save(m); }
}

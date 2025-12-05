package com.pharmacy.app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import com.pharmacy.app.services.MedicineService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class HomeController {

    @Autowired private MedicineService medicineService;

    @GetMapping({"/","/index"})
    public String index(Model model) {
        model.addAttribute("medicines", medicineService.listAll());
        return "index";
    }

    @GetMapping("/menu")
    public String menu(Model model) {
        model.addAttribute("medicines", medicineService.listAll());
        return "menu";
    }

    @GetMapping("/add-product")
    public String addProductForm(Model model) {
        model.addAttribute("medicine", new com.pharmacy.app.models.Medicine());
        return "add_product";
    }

    @PostMapping("/add-product")
    public String addProductSubmit(@ModelAttribute com.pharmacy.app.models.Medicine medicine) {
        medicineService.save(medicine);
        return "redirect:/menu";
    }
}

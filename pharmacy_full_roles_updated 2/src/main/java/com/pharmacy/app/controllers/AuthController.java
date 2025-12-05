package com.pharmacy.app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.pharmacy.app.models.Customer;
import com.pharmacy.app.services.CustomerService;

@Controller
public class AuthController {

    @Autowired private CustomerService customerService;

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "register";
    }

    @PostMapping("/register")
    public String registerSubmit(@ModelAttribute Customer customer, Model model) {
        if (customerService.findByUsername(customer.getUsername()) != null) {
            model.addAttribute("error", "Пользователь с таким именем уже существует");
            return "register";
        }
        customerService.register(customer);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() { return "login"; }
}

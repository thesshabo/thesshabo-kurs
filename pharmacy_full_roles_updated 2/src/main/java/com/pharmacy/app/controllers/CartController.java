package com.pharmacy.app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.pharmacy.app.services.MedicineService;
import com.pharmacy.app.services.Cart;
import com.pharmacy.app.services.OrderService;
import com.pharmacy.app.models.Medicine;
import org.springframework.security.core.Authentication;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired private MedicineService medicineService;
    @Autowired private Cart cart;
    @Autowired private OrderService orderService;

    @PostMapping("/add")
    public String addToCart(@RequestParam Long id, @RequestParam(defaultValue = "1") int qty) {
        Medicine m = medicineService.findById(id);
        if (m != null) cart.add(m, qty);
        return "redirect:/cart/view";
    }

    @GetMapping("/view")
    public String viewCart(Model model) {
        model.addAttribute("items", cart.getItems());
        model.addAttribute("total", cart.total());
        return "cart";
    }

    @PostMapping("/remove")
    public String remove(@RequestParam Long id) {
        cart.remove(id);
        return "redirect:/cart/view";
    }

    @PostMapping("/checkout")
    public String checkout(@RequestParam String address, Authentication authentication, Model model) {
        if (authentication == null) return "redirect:/login";
        orderService.createOrder(authentication.getName(), address, cart);
        model.addAttribute("message", "Заказ успешно оформлен");
        return "order_success";
    }
}

package com.pharmacy.app.services;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.pharmacy.app.repositories.OrderRepository;
import com.pharmacy.app.repositories.CustomerRepository;
import com.pharmacy.app.models.Order;
import com.pharmacy.app.models.OrderItem;
import com.pharmacy.app.models.Customer;
import java.time.Instant;

@Service
public class OrderService {
    @Autowired private OrderRepository orderRepository;
    @Autowired private CustomerRepository customerRepository;

    public Order createOrder(String username, String address, Cart cart) {
        Customer customer = customerRepository.findByUsername(username);
        Order order = new Order();
        order.setCustomer(customer);
        order.setDeliveryAddress(address);
        order.setDatePlaced(Instant.now());
        order.setStatus("В обработке");
        int total = 0;
        for (OrderItem it : cart.getItems()) {
            order.addItem(it);
            total += it.getQuantity() * it.getMedicine().getPrice();
        }
        order.setTotalPrice(total);
        orderRepository.save(order);
        cart.clear();
        return order;
    }
}

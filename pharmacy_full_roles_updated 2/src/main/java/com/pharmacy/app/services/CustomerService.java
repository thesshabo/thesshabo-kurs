package com.pharmacy.app.services;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.pharmacy.app.repositories.CustomerRepository;
import com.pharmacy.app.models.Customer;

@Service
public class CustomerService {
    @Autowired private CustomerRepository customerRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    public Customer register(Customer customer) {
        if (customer.getRole() == null) customer.setRole("USER");
        customer.setPassword(passwordEncoder.encode(customer.getPassword()));
        return customerRepository.save(customer);
    }

    public Customer findByUsername(String username) {
        return customerRepository.findByUsername(username);
    }
}

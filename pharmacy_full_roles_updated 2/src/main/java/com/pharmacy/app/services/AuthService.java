package com.pharmacy.app.services;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.pharmacy.app.repositories.CustomerRepository;
import com.pharmacy.app.models.Customer;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

@Service
public class AuthService implements UserDetailsService {

    @Autowired private CustomerRepository customerRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Customer c = customerRepository.findByUsername(username);
        if (c == null) throw new UsernameNotFoundException("User not found");
        List<SimpleGrantedAuthority> auths = List.of(new SimpleGrantedAuthority("ROLE_" + c.getRole()));
        return User.withUsername(c.getUsername()).password(c.getPassword()).authorities(auths).build();
    }
}

package com.pharmacy.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import com.pharmacy.app.services.AuthService;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Autowired
    private AuthService authService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ADMIN user in-memory
    @Bean
    public InMemoryUserDetailsManager inMemoryUsers(PasswordEncoder encoder) {
        UserDetails admin = User.withUsername("administrator")
                .password(encoder.encode("administrator"))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(admin);
    }

    // DAO provider (users from DB)
    @Bean
    public DaoAuthenticationProvider daoProvider(PasswordEncoder encoder) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(authService);
        provider.setPasswordEncoder(encoder);
        return provider;
    }

    // InMemory provider (admin)
    @Bean
    public DaoAuthenticationProvider inMemoryProvider(InMemoryUserDetailsManager inMemoryUsers,
                                                      PasswordEncoder encoder) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(inMemoryUsers);
        provider.setPasswordEncoder(encoder);
        return provider;
    }

    // Register BOTH providers
    @Bean
    public AuthenticationManager authManager(DaoAuthenticationProvider daoProvider,
                                             DaoAuthenticationProvider inMemoryProvider) {

        return new ProviderManager(List.of(
                inMemoryProvider,  // сначала проверяем админа
                daoProvider        // потом пользователей из БД
        ));
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http,
                                           AuthenticationManager authManager) throws Exception {

        http
                .authenticationManager(authManager)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/css/**", "/js/**", "/images/**", "/register", "/h2-console/**", "/add-product")
                        .permitAll()
                        .requestMatchers("/admin/**", "/add-product")
                        .hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/", true)
                        .permitAll()
                )
                .logout(logout -> logout.permitAll())
                .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"))
                .headers(headers -> headers.frameOptions().disable()); // <— исправлено deprecated

        return http.build();
    }
}

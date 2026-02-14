package com.example.backend.config;

import com.example.backend.entity.User;
import com.example.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        initializeDefaultUsers();
    }
    
    private void initializeDefaultUsers() {
        // Create default admin user if it doesn't exist
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@labalink.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(User.Role.ADMIN);
            admin.setWalletBalance(BigDecimal.valueOf(1000.00));
            admin.setIsActive(true);
            
            userRepository.save(admin);
            log.info("Default admin user created: username=admin, password=admin123");
        }
        
        // Create sample customer user if it doesn't exist
        if (!userRepository.existsByUsername("customer")) {
            User customer = new User();
            customer.setUsername("customer");
            customer.setEmail("customer@labalink.com");
            customer.setPassword(passwordEncoder.encode("customer123"));
            customer.setRole(User.Role.CUSTOMER);
            customer.setWalletBalance(BigDecimal.valueOf(250.00));
            customer.setIsActive(true);
            
            userRepository.save(customer);
            log.info("Default customer user created: username=customer, password=customer123");
        }
        
        // Create sample attendant user if it doesn't exist
        if (!userRepository.existsByUsername("attendant")) {
            User attendant = new User();
            attendant.setUsername("attendant");
            attendant.setEmail("attendant@labalink.com");
            attendant.setPassword(passwordEncoder.encode("attendant123"));
            attendant.setRole(User.Role.ATTENDANT);
            attendant.setWalletBalance(BigDecimal.valueOf(100.00));
            attendant.setIsActive(true);
            
            userRepository.save(attendant);
            log.info("Default attendant user created: username=attendant, password=attendant123");
        }
        
        log.info("Data initialization completed. Total users: {}", userRepository.count());
    }
}
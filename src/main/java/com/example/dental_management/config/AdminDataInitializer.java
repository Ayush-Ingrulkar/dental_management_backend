package com.example.dental_management.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.dental_management.entity.AppUser;
import com.example.dental_management.entity.Role;
import com.example.dental_management.repository.UserRepository;

@Configuration
public class AdminDataInitializer {

    @Bean
    public CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.admin.email:}") String email,
            @Value("${app.admin.password:}") String password) {

        return args -> {

            System.out.println("Admin initializer is running...");
            System.out.println("Admin email configured: " + !email.isBlank());

            if (email.isBlank() || password.isBlank()) {
                throw new IllegalStateException(
                    "Configure ADMIN_EMAIL and ADMIN_PASSWORD."
                );
            }

            if (!userRepository.existsByEmail(email)) {
                AppUser admin = new AppUser();

                admin.setEmail(email);
                admin.setPassword(passwordEncoder.encode(password));
                admin.setRole(Role.ADMIN);

                userRepository.save(admin);

                System.out.println("Initial admin account created successfully.");
            } else {
                System.out.println("Admin account already exists.");
            }
        };
    }
}


package com.group8.studentmanagement.config;

import com.group8.studentmanagement.model.User;
import com.group8.studentmanagement.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
public class AdminAccountInitializer {

    @Bean
    CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            Environment environment) {

        return args -> {

            String username = environment.getProperty("ADMIN_USERNAME");
            String password = environment.getProperty("ADMIN_PASSWORD");

            if (username == null || password == null) {
                System.out.println("Admin account not created: credentials not configured.");
                return;
            }

            // The administrator may have changed their username in the profile page.
            // Check the ADMIN role as well so a restart never creates a duplicate admin.
            if (userRepository.findByUsername(username).isPresent()
                    || userRepository.existsByRoleIgnoreCase("ADMIN")) {
                System.out.println("Admin account already exists.");
                return;
            }

            User admin = new User();
            admin.setUsername(username);
            admin.setPasswordHash(passwordEncoder.encode(password));
            admin.setRole("ADMIN");
            admin.setCreatedAt(LocalDateTime.now());

            userRepository.save(admin);

            System.out.println("Admin account created successfully.");
        };
    }
}

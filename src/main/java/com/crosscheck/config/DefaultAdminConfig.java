package com.crosscheck.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.crosscheck.entity.User;
import com.crosscheck.enums.Role;
import com.crosscheck.repository.UserRepository;

@Configuration
public class DefaultAdminConfig {

    @Bean
    CommandLineRunner createAdmin(UserRepository userRepository,
                                  PasswordEncoder passwordEncoder) {

        return args -> {

            if (userRepository.findByEmail("admin@crosscheck.com").isEmpty()) {

                User admin = new User();

                admin.setFullName("Super Admin");
                admin.setEmail("admin@crosscheck.com");
                admin.setPassword(passwordEncoder.encode("Admin@123"));
                admin.setRole(Role.ADMIN);

                admin.setEnabled(true);
                admin.setAccountNonExpired(true);
                admin.setAccountNonLocked(true);
                admin.setCredentialsNonExpired(true);

                userRepository.save(admin);

                System.out.println("=================================");
                System.out.println("Default Admin Created");
                System.out.println("Email    : admin@crosscheck.com");
                System.out.println("Password : Admin@123");
                System.out.println("=================================");
            }
        };
    }
}
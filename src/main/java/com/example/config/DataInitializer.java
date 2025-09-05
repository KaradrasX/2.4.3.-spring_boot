package com.example.config;

import com.example.model.Role;
import com.example.model.User;
import com.example.repository.RoleRepository;
import com.example.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner seedUsers(RoleRepository roleRepo,
                                       UserRepository userRepo,
                                       PasswordEncoder encoder) {
        return args -> {
            Role roleUser = roleRepo.findByName("ROLE_USER").orElseGet(() -> roleRepo.save(new Role("ROLE_USER")));
            Role roleAdmin = roleRepo.findByName("ROLE_ADMIN").orElseGet(() -> roleRepo.save(new Role("ROLE_ADMIN")));

            if (userRepo.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin"));
                admin.setName("Admin");
                admin.setEmail("admin@example.com");
                admin.setRoles(Set.of(roleAdmin, roleUser));
                userRepo.save(admin);
            }

            if (userRepo.findByUsername("user").isEmpty()) {
                User user = new User();
                user.setUsername("user");
                user.setPassword(encoder.encode("user"));
                user.setName("User");
                user.setEmail("user@example.com");
                user.setRoles(Set.of(roleUser));
                userRepo.save(user);
            }
        };
    }
}

//Логины/пароли для входа: admin/admin, user/user.

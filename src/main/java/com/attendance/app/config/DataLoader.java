package com.attendance.app.config;

import com.attendance.app.model.User;
import com.attendance.app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByEmail("wasim@aol.com").isEmpty()) {
            User admin = new User();
            admin.setEmail("wasim@aol.com");
            admin.setPassword(passwordEncoder.encode("Admin@1234"));
            admin.setRole("ROLE_ADMIN");
            userRepository.save(admin);
            System.out.println("Default admin user created. Please change the password after first login.");
        }
    }
}

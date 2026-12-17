package com.example.springboot4security.security;

import com.example.springboot4security.model.Role;
import com.example.springboot4security.model.User;
import com.example.springboot4security.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        User admin = new User("admin", passwordEncoder.encode("admin"), Role.ADMIN);
        User user = new User("user", passwordEncoder.encode("user"), Role.USER);
        userRepository.save(admin);
        userRepository.save(user);
    }
}

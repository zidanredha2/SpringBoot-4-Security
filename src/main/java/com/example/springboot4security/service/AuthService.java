package com.example.springboot4security.service;

import com.example.springboot4security.dto.RegisterRequest;
import com.example.springboot4security.exception.UsernameAlreadyExistsException;
import com.example.springboot4security.model.Role;
import com.example.springboot4security.model.User;
import com.example.springboot4security.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    public AuthService(UserRepository userRepository, PasswordEncoder encoder){
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    public void userRegistration(RegisterRequest req) {
        if (userRepository.findByUsername(req.getUsername()).isPresent()) {
            throw new UsernameAlreadyExistsException(req.getUsername());
        }
        User user = new User(req.getUsername(),
                encoder.encode(req.getPassword()),
                Role.USER);
        userRepository.save(user);
    }
}

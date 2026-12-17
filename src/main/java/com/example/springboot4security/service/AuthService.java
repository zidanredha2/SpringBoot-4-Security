package com.example.springboot4security.service;

import com.example.springboot4security.dto.RegisterRequest;
import com.example.springboot4security.exception.UsernameAlreadyExistsException;
import com.example.springboot4security.model.Role;
import com.example.springboot4security.model.User;
import com.example.springboot4security.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    public AuthService(UserRepository userRepository, PasswordEncoder encoder){
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    public User userRegistration(RegisterRequest req) {
        if (userRepository.findByUsername(req.username()).isPresent()) {
            throw new UsernameAlreadyExistsException(req.username());
        }
        User user = new User(req.username(),
                encoder.encode(req.password()),
                Role.USER);
        return userRepository.save(user);
    }

    public Optional<User> getUser(String username){
        return userRepository.findByUsername(username);
    }
}

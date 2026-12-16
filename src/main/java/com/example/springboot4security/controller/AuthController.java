package com.example.springboot4security.controller;

import com.example.springboot4security.dto.RegisterRequest;
import com.example.springboot4security.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.Map;

@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @GetMapping("/home")
    public String home(){
        return "This is a public home page!";
    }

    @GetMapping("/dashboard")
    @PreAuthorize("isAuthenticated()")
    public String dashboard(){
        String user = SecurityContextHolder.getContext().getAuthentication().getName();
        return "Welcome to the dashboard, " + user + "!";
    }

    @GetMapping("/user-management")
    @PreAuthorize("hasRole('ADMIN')")
    public String userManagement(){
        return "Hello admin! this is the user management page!";
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequest req, BindingResult bindingResult){
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error ->
                    errors.put(error.getField(), error.getDefaultMessage())
            );
            return ResponseEntity.badRequest().body(errors);
        }
        authService.userRegistration(req);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}

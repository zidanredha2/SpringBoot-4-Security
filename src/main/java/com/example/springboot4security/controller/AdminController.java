package com.example.springboot4security.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {
    @GetMapping("/user-management")
    @PreAuthorize("hasRole('ADMIN')")
    public String userManagement(){
        return "Hello admin! this is the user management page!";
    }
}

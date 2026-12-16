package com.example.springboot4security.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
public class SiteMapController {
    @GetMapping("/home")
    public String home(){
        return "This is a public home page!";
    }

    @GetMapping("/dashboard")
    @PreAuthorize("isAuthenticated()")
    public String dashboard(){
        String user = Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getName();
        return "Welcome to the dashboard, " + user + "!";
    }
}

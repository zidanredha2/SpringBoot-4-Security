package com.example.springboot4security.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;

import java.util.Objects;

public record RegisterRequest(
        @NotBlank(message = "Username is required")
        String username,

        @NotBlank(message = "Password is required")
        String password,

        @NotBlank(message = "Confirm password is required")
        String confirmPassword
) {
    @AssertTrue(message = "The confirmation password does not match with the password.")
    public boolean isPasswordConfirmed() {
        return Objects.equals(password, confirmPassword);
    }
}
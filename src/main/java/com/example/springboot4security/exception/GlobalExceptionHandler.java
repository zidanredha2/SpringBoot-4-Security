package com.example.springboot4security.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsernameAlreadyExistsException.class)
    public ResponseEntity<Map<String, String>> handleDuplicateUsername(
            UsernameAlreadyExistsException ex
    ){
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of(
                        "username", ex.getUsername(),
                        "message", ex.getMessage()
                ));
    }
}

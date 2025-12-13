package com.sweetshop.sweet_shop_backend.controller;

import com.sweetshop.sweet_shop_backend.model.AuthResponse;
import com.sweetshop.sweet_shop_backend.model.LoginRequest;
import com.sweetshop.sweet_shop_backend.model.RegisterRequest;
import com.sweetshop.sweet_shop_backend.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Register a new user.
     * Request body: { "name": "...", "email": "...", "password": "..." }
     * Response: { "token": "..." }
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            AuthResponse response = authService.register(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException ex) {
            // For now return 400 with message; later you can create custom exceptions and handlers
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    /**
     * Login user.
     * Request body: { "email": "...", "password": "..." }
     * Response: { "token": "..." }
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            AuthResponse response = authService.login(request);
            return ResponseEntity.ok(response);
        } catch (Exception ex) {
            // authenticationManager will throw an exception for bad credentials
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
        }
    }
}

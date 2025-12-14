package com.sweetshop.sweet_shop_backend.controller;

import com.sweetshop.sweet_shop_backend.model.AuthResponse;
import com.sweetshop.sweet_shop_backend.model.LoginRequest;
import com.sweetshop.sweet_shop_backend.model.RegisterRequest;
import com.sweetshop.sweet_shop_backend.service.AuthService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @Value("${admin.secret.key}")
    private String adminSecretKey;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // ---------------- USER REGISTRATION ----------------
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        AuthResponse response = authService.registerUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ---------------- USER LOGIN ----------------
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    // ---------------- ADMIN REGISTRATION (SECURED) ----------------
    @PostMapping("/register-admin")
    public ResponseEntity<AuthResponse> registerAdmin(
            @RequestBody RegisterRequest request,
            @RequestHeader("X-ADMIN-KEY") String adminKey
    ) {
        if (!adminSecretKey.equals(adminKey)) {
            throw new RuntimeException("Invalid admin key");
        }

        AuthResponse response = authService.registerAdmin(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}

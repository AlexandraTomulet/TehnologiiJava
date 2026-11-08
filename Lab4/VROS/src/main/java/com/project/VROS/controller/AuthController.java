package com.project.VROS.controller;

import com.project.VROS.dto.AuthResponse;
import com.project.VROS.dto.LoginRequest;
import com.project.VROS.dto.RegisterRequest;
import com.project.VROS.dto.RegisterResponse;
import com.project.VROS.service.AuthService;
import com.project.VROS.service.RegistrationService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    private final AuthService authService;
    private final RegistrationService registrationService;

    public AuthController(
            AuthService authService,
            RegistrationService registrationService) {
        this.authService = authService;
        this.registrationService = registrationService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {

        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/api/auth/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        return ResponseEntity.status(201)
                .body(registrationService.register(request));
    }
}

package com.agromarket.controllers;

import com.agromarket.dto.LoginRequest;
import com.agromarket.dto.RegisterRequest;
import com.agromarket.entities.Usuario;
import com.agromarket.services.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Validated @RequestBody RegisterRequest req) {
        Usuario created = authService.register(req);
        return ResponseEntity.ok(created);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Validated @RequestBody LoginRequest req) {
        authService.login(req);
        return ResponseEntity.ok("Autenticado");
    }
}

package com.example.project2.controller;

import com.example.project2.dto.AuthRequest;
import com.example.project2.dto.AuthResponse;
import com.example.project2.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Аутентификация", description = "API для регистрации и входа")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    @Operation(summary = "Регистрация нового пользователя")
    public CompletableFuture<ResponseEntity<AuthResponse>> register(@Valid @RequestBody AuthRequest request) {
        return authService.register(request)
                .thenApply(ResponseEntity::ok);
    }

    @PostMapping("/login")
    @Operation(summary = "Вход в систему")
    public CompletableFuture<ResponseEntity<AuthResponse>> login(@Valid @RequestBody AuthRequest request) {
        return authService.login(request)
                .thenApply(ResponseEntity::ok);
    }
}


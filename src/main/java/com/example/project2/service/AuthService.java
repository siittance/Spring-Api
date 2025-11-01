package com.example.project2.service;

import com.example.project2.dto.AuthRequest;
import com.example.project2.dto.AuthResponse;
import com.example.project2.model.User;
import com.example.project2.repository.UserRepository;
import com.example.project2.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.CompletableFuture;

@Service
@Transactional
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Async
    public CompletableFuture<AuthResponse> register(AuthRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Пользователь с таким именем уже существует");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getUsername() + "@florencee.com");
        user.setFirstName("User");
        user.setLastName("User");
        user.setRole(User.Role.USER);
        user.setIsActive(true);

        user = userRepository.save(user);

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());
        return CompletableFuture.completedFuture(new AuthResponse(token, user.getUsername(), user.getRole().name()));
    }

    @Async
    public CompletableFuture<AuthResponse> login(AuthRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );

            User user = userRepository.findByUsername(request.getUsername())
                    .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));

            if (!user.getIsActive()) {
                throw new IllegalArgumentException("Пользователь деактивирован");
            }

            String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());
            return CompletableFuture.completedFuture(new AuthResponse(token, user.getUsername(), user.getRole().name()));
        } catch (Exception e) {
            throw new IllegalArgumentException("Неверное имя пользователя или пароль");
        }
    }
}


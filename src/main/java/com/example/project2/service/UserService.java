package com.example.project2.service;

import com.example.project2.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface UserService {
    CompletableFuture<User> createUser(User user);
    CompletableFuture<User> getUserById(Long id);
    CompletableFuture<User> getUserByUsername(String username);
    CompletableFuture<List<User>> getAllUsers();
    CompletableFuture<Page<User>> getAllUsers(Pageable pageable);
    CompletableFuture<User> updateUser(Long id, User user);
    CompletableFuture<Void> deleteUser(Long id);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}


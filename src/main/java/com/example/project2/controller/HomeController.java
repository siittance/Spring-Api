package com.example.project2.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public ResponseEntity<Map<String, String>> home() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Добро пожаловать в Florencee REST API");
        response.put("swagger", "http://localhost:8888/swagger-ui/index.html");
        response.put("h2-console", "http://localhost:8888/h2-console");
        return ResponseEntity.ok(response);
    }
}


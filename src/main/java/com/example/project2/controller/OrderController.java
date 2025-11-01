package com.example.project2.controller;

import com.example.project2.dto.OrderRequest;
import com.example.project2.model.Order;
import com.example.project2.service.OrderService;
import com.example.project2.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Заказы", description = "API для управления заказами")
@SecurityRequirement(name = "bearerAuth")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    @PostMapping
    @Operation(summary = "Создать новый заказ")
    public CompletableFuture<ResponseEntity<Order>> createOrder(
            @Valid @RequestBody OrderRequest orderRequest,
            Authentication authentication) {
        String username = authentication.getName();
        return userService.getUserByUsername(username)
                .thenCompose(user -> orderService.createOrder(user.getId(), orderRequest))
                .thenApply(ResponseEntity.status(HttpStatus.CREATED)::body);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить заказ по ID")
    public CompletableFuture<ResponseEntity<Order>> getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id)
                .thenApply(ResponseEntity::ok);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Получить заказы пользователя")
    public CompletableFuture<ResponseEntity<List<Order>>> getOrdersByUserId(@PathVariable Long userId) {
        return orderService.getOrdersByUserId(userId)
                .thenApply(ResponseEntity::ok);
    }

    @GetMapping
    @Operation(summary = "Получить все заказы")
    public CompletableFuture<ResponseEntity<List<Order>>> getAllOrders(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {
        if (page != null && size != null) {
            Pageable pageable = Pageable.ofSize(size).withPage(page);
            return orderService.getAllOrders(pageable)
                    .thenApply(orders -> ResponseEntity.ok(orders.getContent()));
        }
        return orderService.getAllOrders()
                .thenApply(ResponseEntity::ok);
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Обновить статус заказа")
    public CompletableFuture<ResponseEntity<Order>> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam Order.OrderStatus status) {
        return orderService.updateOrderStatus(id, status)
                .thenApply(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить заказ")
    public CompletableFuture<ResponseEntity<Void>> deleteOrder(@PathVariable Long id) {
        return orderService.deleteOrder(id)
                .thenApply(v -> ResponseEntity.noContent().build());
    }
}


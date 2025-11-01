package com.example.project2.service;

import com.example.project2.dto.OrderRequest;
import com.example.project2.model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface OrderService {
    CompletableFuture<Order> createOrder(Long userId, OrderRequest orderRequest);
    CompletableFuture<Order> getOrderById(Long id);
    CompletableFuture<List<Order>> getOrdersByUserId(Long userId);
    CompletableFuture<List<Order>> getAllOrders();
    CompletableFuture<Page<Order>> getAllOrders(Pageable pageable);
    CompletableFuture<Order> updateOrderStatus(Long id, Order.OrderStatus status);
    CompletableFuture<Void> deleteOrder(Long id);
}


package com.example.project2.service;

import com.example.project2.dto.OrderItemRequest;
import com.example.project2.dto.OrderRequest;
import com.example.project2.model.*;
import com.example.project2.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FlowerRepository flowerRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Override
    @Async
    public CompletableFuture<Order> createOrder(Long userId, OrderRequest orderRequest) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден с ID: " + userId));

        Order order = new Order();
        order.setUser(user);
        order.setDeliveryAddress(orderRequest.getDeliveryAddress());
        order.setComment(orderRequest.getComment());
        order.setStatus(Order.OrderStatus.PENDING);

        Order savedOrder = orderRepository.save(order);

        for (OrderItemRequest itemRequest : orderRequest.getItems()) {
            Flower flower = flowerRepository.findById(itemRequest.getFlowerId())
                    .orElseThrow(() -> new RuntimeException("Цветок не найден с ID: " + itemRequest.getFlowerId()));

            if (flower.getStockQuantity() < itemRequest.getQuantity()) {
                throw new IllegalArgumentException("Недостаточно товара на складе: " + flower.getName());
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(savedOrder);
            orderItem.setFlower(flower);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setPrice(flower.getPrice());

            savedOrder.getItems().add(orderItem);

            flower.setStockQuantity(flower.getStockQuantity() - itemRequest.getQuantity());
            flowerRepository.save(flower);
        }

        return CompletableFuture.completedFuture(orderRepository.save(savedOrder));
    }

    @Override
    @Async
    public CompletableFuture<Order> getOrderById(Long id) {
        return CompletableFuture.completedFuture(
                orderRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Заказ не найден с ID: " + id))
        );
    }

    @Override
    @Async
    public CompletableFuture<List<Order>> getOrdersByUserId(Long userId) {
        return CompletableFuture.completedFuture(orderRepository.findByUserId(userId));
    }

    @Override
    @Async
    public CompletableFuture<List<Order>> getAllOrders() {
        return CompletableFuture.completedFuture(orderRepository.findAll());
    }

    @Override
    @Async
    public CompletableFuture<Page<Order>> getAllOrders(Pageable pageable) {
        return CompletableFuture.completedFuture(orderRepository.findAll(pageable));
    }

    @Override
    @Async
    public CompletableFuture<Order> updateOrderStatus(Long id, Order.OrderStatus status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Заказ не найден с ID: " + id));

        order.setStatus(status);
        return CompletableFuture.completedFuture(orderRepository.save(order));
    }

    @Override
    @Async
    public CompletableFuture<Void> deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Заказ не найден с ID: " + id);
        }
        orderRepository.deleteById(id);
        return CompletableFuture.completedFuture(null);
    }
}


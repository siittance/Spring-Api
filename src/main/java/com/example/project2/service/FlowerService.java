package com.example.project2.service;

import com.example.project2.model.Flower;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface FlowerService {
    CompletableFuture<Flower> createFlower(Flower flower);
    CompletableFuture<Flower> getFlowerById(Long id);
    CompletableFuture<List<Flower>> getAllFlowers();
    CompletableFuture<Page<Flower>> getAllFlowers(Pageable pageable);
    CompletableFuture<List<Flower>> getFlowersByCategory(Long categoryId);
    CompletableFuture<List<Flower>> getFlowersBySupplier(Long supplierId);
    CompletableFuture<List<Flower>> searchFlowersByName(String name);
    CompletableFuture<Flower> updateFlower(Long id, Flower flower);
    CompletableFuture<Void> deleteFlower(Long id);
}


package com.example.project2.service;

import com.example.project2.model.Category;
import com.example.project2.model.Flower;
import com.example.project2.model.Supplier;
import com.example.project2.repository.CategoryRepository;
import com.example.project2.repository.FlowerRepository;
import com.example.project2.repository.SupplierRepository;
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
public class FlowerServiceImpl implements FlowerService {

    @Autowired
    private FlowerRepository flowerRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Override
    @Async
    public CompletableFuture<Flower> createFlower(Flower flower) {
        Category category = categoryRepository.findById(flower.getCategory().getId())
                .orElseThrow(() -> new RuntimeException("Категория не найдена"));
        Supplier supplier = supplierRepository.findById(flower.getSupplier().getId())
                .orElseThrow(() -> new RuntimeException("Поставщик не найден"));

        flower.setCategory(category);
        flower.setSupplier(supplier);

        return CompletableFuture.completedFuture(flowerRepository.save(flower));
    }

    @Override
    @Async
    public CompletableFuture<Flower> getFlowerById(Long id) {
        return CompletableFuture.completedFuture(
                flowerRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Цветок не найден с ID: " + id))
        );
    }

    @Override
    @Async
    public CompletableFuture<List<Flower>> getAllFlowers() {
        return CompletableFuture.completedFuture(flowerRepository.findAll());
    }

    @Override
    @Async
    public CompletableFuture<Page<Flower>> getAllFlowers(Pageable pageable) {
        return CompletableFuture.completedFuture(flowerRepository.findAll(pageable));
    }

    @Override
    @Async
    public CompletableFuture<List<Flower>> getFlowersByCategory(Long categoryId) {
        return CompletableFuture.completedFuture(flowerRepository.findByCategoryId(categoryId));
    }

    @Override
    @Async
    public CompletableFuture<List<Flower>> getFlowersBySupplier(Long supplierId) {
        return CompletableFuture.completedFuture(flowerRepository.findBySupplierId(supplierId));
    }

    @Override
    @Async
    public CompletableFuture<List<Flower>> searchFlowersByName(String name) {
        return CompletableFuture.completedFuture(flowerRepository.findByNameContaining(name));
    }

    @Override
    @Async
    public CompletableFuture<Flower> updateFlower(Long id, Flower flower) {
        Flower existingFlower = flowerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Цветок не найден с ID: " + id));

        existingFlower.setName(flower.getName());
        existingFlower.setDescription(flower.getDescription());
        existingFlower.setPrice(flower.getPrice());
        existingFlower.setStockQuantity(flower.getStockQuantity());
        existingFlower.setImageUrl(flower.getImageUrl());

        if (flower.getCategory() != null && flower.getCategory().getId() != null) {
            Category category = categoryRepository.findById(flower.getCategory().getId())
                    .orElseThrow(() -> new RuntimeException("Категория не найдена"));
            existingFlower.setCategory(category);
        }

        if (flower.getSupplier() != null && flower.getSupplier().getId() != null) {
            Supplier supplier = supplierRepository.findById(flower.getSupplier().getId())
                    .orElseThrow(() -> new RuntimeException("Поставщик не найден"));
            existingFlower.setSupplier(supplier);
        }

        return CompletableFuture.completedFuture(flowerRepository.save(existingFlower));
    }

    @Override
    @Async
    public CompletableFuture<Void> deleteFlower(Long id) {
        if (!flowerRepository.existsById(id)) {
            throw new RuntimeException("Цветок не найден с ID: " + id);
        }
        flowerRepository.deleteById(id);
        return CompletableFuture.completedFuture(null);
    }
}


package com.example.project2.service;

import com.example.project2.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface CategoryService {
    CompletableFuture<Category> createCategory(Category category);
    CompletableFuture<Category> getCategoryById(Long id);
    CompletableFuture<List<Category>> getAllCategories();
    CompletableFuture<Page<Category>> getAllCategories(Pageable pageable);
    CompletableFuture<Category> updateCategory(Long id, Category category);
    CompletableFuture<Void> deleteCategory(Long id);
    boolean existsByName(String name);
}


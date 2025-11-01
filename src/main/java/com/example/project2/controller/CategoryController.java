package com.example.project2.controller;

import com.example.project2.model.Category;
import com.example.project2.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/categories")
@Tag(name = "Категории", description = "API для управления категориями цветов")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    @Operation(summary = "Создать новую категорию")
    public CompletableFuture<ResponseEntity<Category>> createCategory(@Valid @RequestBody Category category) {
        return categoryService.createCategory(category)
                .thenApply(ResponseEntity.status(HttpStatus.CREATED)::body);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить категорию по ID")
    public CompletableFuture<ResponseEntity<Category>> getCategoryById(@PathVariable Long id) {
        return categoryService.getCategoryById(id)
                .thenApply(ResponseEntity::ok);
    }

    @GetMapping
    @Operation(summary = "Получить все категории")
    public CompletableFuture<ResponseEntity<List<Category>>> getAllCategories(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {
        if (page != null && size != null) {
            Pageable pageable = Pageable.ofSize(size).withPage(page);
            return categoryService.getAllCategories(pageable)
                    .thenApply(categories -> ResponseEntity.ok(categories.getContent()));
        }
        return categoryService.getAllCategories()
                .thenApply(ResponseEntity::ok);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить категорию")
    public CompletableFuture<ResponseEntity<Category>> updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody Category category) {
        return categoryService.updateCategory(id, category)
                .thenApply(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить категорию")
    public CompletableFuture<ResponseEntity<Void>> deleteCategory(@PathVariable Long id) {
        return categoryService.deleteCategory(id)
                .thenApply(v -> ResponseEntity.noContent().build());
    }
}


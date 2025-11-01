package com.example.project2.controller;

import com.example.project2.model.Flower;
import com.example.project2.service.FlowerService;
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
@RequestMapping("/api/flowers")
@Tag(name = "Цветы", description = "API для управления цветами")
public class FlowerController {

    @Autowired
    private FlowerService flowerService;

    @PostMapping
    @Operation(summary = "Создать новый цветок")
    public CompletableFuture<ResponseEntity<Flower>> createFlower(@Valid @RequestBody Flower flower) {
        return flowerService.createFlower(flower)
                .thenApply(ResponseEntity.status(HttpStatus.CREATED)::body);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить цветок по ID")
    public CompletableFuture<ResponseEntity<Flower>> getFlowerById(@PathVariable Long id) {
        return flowerService.getFlowerById(id)
                .thenApply(ResponseEntity::ok);
    }

    @GetMapping
    @Operation(summary = "Получить все цветы")
    public CompletableFuture<ResponseEntity<List<Flower>>> getAllFlowers(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {
        if (page != null && size != null) {
            Pageable pageable = Pageable.ofSize(size).withPage(page);
            return flowerService.getAllFlowers(pageable)
                    .thenApply(flowers -> ResponseEntity.ok(flowers.getContent()));
        }
        return flowerService.getAllFlowers()
                .thenApply(ResponseEntity::ok);
    }

    @GetMapping("/category/{categoryId}")
    @Operation(summary = "Получить цветы по категории")
    public CompletableFuture<ResponseEntity<List<Flower>>> getFlowersByCategory(@PathVariable Long categoryId) {
        return flowerService.getFlowersByCategory(categoryId)
                .thenApply(ResponseEntity::ok);
    }

    @GetMapping("/supplier/{supplierId}")
    @Operation(summary = "Получить цветы по поставщику")
    public CompletableFuture<ResponseEntity<List<Flower>>> getFlowersBySupplier(@PathVariable Long supplierId) {
        return flowerService.getFlowersBySupplier(supplierId)
                .thenApply(ResponseEntity::ok);
    }

    @GetMapping("/search")
    @Operation(summary = "Поиск цветов по названию")
    public CompletableFuture<ResponseEntity<List<Flower>>> searchFlowers(@RequestParam String name) {
        return flowerService.searchFlowersByName(name)
                .thenApply(ResponseEntity::ok);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить цветок")
    public CompletableFuture<ResponseEntity<Flower>> updateFlower(
            @PathVariable Long id,
            @Valid @RequestBody Flower flower) {
        return flowerService.updateFlower(id, flower)
                .thenApply(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить цветок")
    public CompletableFuture<ResponseEntity<Void>> deleteFlower(@PathVariable Long id) {
        return flowerService.deleteFlower(id)
                .thenApply(v -> ResponseEntity.noContent().build());
    }
}


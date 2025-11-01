package com.example.project2.controller;

import com.example.project2.model.Supplier;
import com.example.project2.service.SupplierService;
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
@RequestMapping("/api/suppliers")
@Tag(name = "Поставщики", description = "API для управления поставщиками")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @PostMapping
    @Operation(summary = "Создать нового поставщика")
    public CompletableFuture<ResponseEntity<Supplier>> createSupplier(@Valid @RequestBody Supplier supplier) {
        return supplierService.createSupplier(supplier)
                .thenApply(ResponseEntity.status(HttpStatus.CREATED)::body);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить поставщика по ID")
    public CompletableFuture<ResponseEntity<Supplier>> getSupplierById(@PathVariable Long id) {
        return supplierService.getSupplierById(id)
                .thenApply(ResponseEntity::ok);
    }

    @GetMapping
    @Operation(summary = "Получить всех поставщиков")
    public CompletableFuture<ResponseEntity<List<Supplier>>> getAllSuppliers(
            @RequestParam(required = false) Boolean activeOnly,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {
        if (Boolean.TRUE.equals(activeOnly)) {
            return supplierService.getActiveSuppliers()
                    .thenApply(ResponseEntity::ok);
        }
        if (page != null && size != null) {
            Pageable pageable = Pageable.ofSize(size).withPage(page);
            return supplierService.getAllSuppliers(pageable)
                    .thenApply(suppliers -> ResponseEntity.ok(suppliers.getContent()));
        }
        return supplierService.getAllSuppliers()
                .thenApply(ResponseEntity::ok);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить поставщика")
    public CompletableFuture<ResponseEntity<Supplier>> updateSupplier(
            @PathVariable Long id,
            @Valid @RequestBody Supplier supplier) {
        return supplierService.updateSupplier(id, supplier)
                .thenApply(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить поставщика")
    public CompletableFuture<ResponseEntity<Void>> deleteSupplier(@PathVariable Long id) {
        return supplierService.deleteSupplier(id)
                .thenApply(v -> ResponseEntity.noContent().build());
    }
}


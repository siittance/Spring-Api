package com.example.project2.service;

import com.example.project2.model.Supplier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface SupplierService {
    CompletableFuture<Supplier> createSupplier(Supplier supplier);
    CompletableFuture<Supplier> getSupplierById(Long id);
    CompletableFuture<List<Supplier>> getAllSuppliers();
    CompletableFuture<List<Supplier>> getActiveSuppliers();
    CompletableFuture<Page<Supplier>> getAllSuppliers(Pageable pageable);
    CompletableFuture<Supplier> updateSupplier(Long id, Supplier supplier);
    CompletableFuture<Void> deleteSupplier(Long id);
    boolean existsByEmail(String email);
}


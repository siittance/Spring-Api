package com.example.project2.service;

import com.example.project2.model.Supplier;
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
public class SupplierServiceImpl implements SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    @Override
    @Async
    public CompletableFuture<Supplier> createSupplier(Supplier supplier) {
        if (supplierRepository.existsByEmail(supplier.getEmail())) {
            throw new IllegalArgumentException("Поставщик с таким email уже существует");
        }
        return CompletableFuture.completedFuture(supplierRepository.save(supplier));
    }

    @Override
    @Async
    public CompletableFuture<Supplier> getSupplierById(Long id) {
        return CompletableFuture.completedFuture(
                supplierRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Поставщик не найден с ID: " + id))
        );
    }

    @Override
    @Async
    public CompletableFuture<List<Supplier>> getAllSuppliers() {
        return CompletableFuture.completedFuture(supplierRepository.findAll());
    }

    @Override
    @Async
    public CompletableFuture<List<Supplier>> getActiveSuppliers() {
        return CompletableFuture.completedFuture(supplierRepository.findByIsActiveTrue());
    }

    @Override
    @Async
    public CompletableFuture<Page<Supplier>> getAllSuppliers(Pageable pageable) {
        return CompletableFuture.completedFuture(supplierRepository.findAll(pageable));
    }

    @Override
    @Async
    public CompletableFuture<Supplier> updateSupplier(Long id, Supplier supplier) {
        Supplier existingSupplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Поставщик не найден с ID: " + id));

        if (!existingSupplier.getEmail().equals(supplier.getEmail()) &&
            supplierRepository.existsByEmail(supplier.getEmail())) {
            throw new IllegalArgumentException("Поставщик с таким email уже существует");
        }

        existingSupplier.setName(supplier.getName());
        existingSupplier.setPhone(supplier.getPhone());
        existingSupplier.setEmail(supplier.getEmail());
        existingSupplier.setAddress(supplier.getAddress());
        existingSupplier.setIsActive(supplier.getIsActive());

        return CompletableFuture.completedFuture(supplierRepository.save(existingSupplier));
    }

    @Override
    @Async
    public CompletableFuture<Void> deleteSupplier(Long id) {
        if (!supplierRepository.existsById(id)) {
            throw new RuntimeException("Поставщик не найден с ID: " + id);
        }
        supplierRepository.deleteById(id);
        return CompletableFuture.completedFuture(null);
    }

    @Override
    public boolean existsByEmail(String email) {
        return supplierRepository.existsByEmail(email);
    }
}


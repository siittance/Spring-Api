package com.example.project2.repository;

import com.example.project2.model.Flower;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface FlowerRepository extends JpaRepository<Flower, Long> {
    List<Flower> findByCategoryId(Long categoryId);
    List<Flower> findBySupplierId(Long supplierId);
    
    @Query("SELECT f FROM Flower f WHERE f.stockQuantity > 0")
    List<Flower> findAvailableFlowers();
    
    @Query("SELECT f FROM Flower f WHERE f.name LIKE %:name%")
    List<Flower> findByNameContaining(@Param("name") String name);
}


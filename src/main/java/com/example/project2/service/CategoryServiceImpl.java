package com.example.project2.service;

import com.example.project2.model.Category;
import com.example.project2.repository.CategoryRepository;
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
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    @Async
    public CompletableFuture<Category> createCategory(Category category) {
        if (categoryRepository.existsByName(category.getName())) {
            throw new IllegalArgumentException("Категория с таким названием уже существует");
        }
        return CompletableFuture.completedFuture(categoryRepository.save(category));
    }

    @Override
    @Async
    public CompletableFuture<Category> getCategoryById(Long id) {
        return CompletableFuture.completedFuture(
                categoryRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Категория не найдена с ID: " + id))
        );
    }

    @Override
    @Async
    public CompletableFuture<List<Category>> getAllCategories() {
        return CompletableFuture.completedFuture(categoryRepository.findAll());
    }

    @Override
    @Async
    public CompletableFuture<Page<Category>> getAllCategories(Pageable pageable) {
        return CompletableFuture.completedFuture(categoryRepository.findAll(pageable));
    }

    @Override
    @Async
    public CompletableFuture<Category> updateCategory(Long id, Category category) {
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Категория не найдена с ID: " + id));

        if (!existingCategory.getName().equals(category.getName()) &&
            categoryRepository.existsByName(category.getName())) {
            throw new IllegalArgumentException("Категория с таким названием уже существует");
        }

        existingCategory.setName(category.getName());
        existingCategory.setDescription(category.getDescription());

        return CompletableFuture.completedFuture(categoryRepository.save(existingCategory));
    }

    @Override
    @Async
    public CompletableFuture<Void> deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new RuntimeException("Категория не найдена с ID: " + id);
        }
        categoryRepository.deleteById(id);
        return CompletableFuture.completedFuture(null);
    }

    @Override
    public boolean existsByName(String name) {
        return categoryRepository.existsByName(name);
    }
}


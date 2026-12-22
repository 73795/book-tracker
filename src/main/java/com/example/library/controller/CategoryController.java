package com.example.library.controller;

import com.example.library.Category;
import com.example.library.repository.CategoryRepository;
import io.micronaut.http.annotation.*;

@Controller("/categories")
public class CategoryController {

    private final CategoryRepository categoryRepository;

    public CategoryController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Get
    public Iterable<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}
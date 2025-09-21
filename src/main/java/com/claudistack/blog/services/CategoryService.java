package com.claudistack.blog.services;

import com.claudistack.blog.entities.Category;
import com.claudistack.blog.repositories.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
@AllArgsConstructor
@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }
    public Category getCategory(Long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
    }
    public Category createCategory(String name) {
        var category = categoryRepository.findCategoryByName(name).orElse(null);
        if (category != null) {
            throw new RuntimeException("Category already exists");
        }
        var newCategory = new Category();
        newCategory.setName(name);
        categoryRepository.save(newCategory);
        return newCategory;
    }
    public Category updateCategory(Long id, String name) {
        var category = categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
        var checkName = categoryRepository.findCategoryByName(name).orElse(null);
        if (checkName != null) {
            throw new RuntimeException("Category already exists");
        }
        category.setName(name);
        categoryRepository.save(category);
        return category;
    }
    public void deleteCategory(Long id) {
        var category = categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
        categoryRepository.delete(category);
    }
}

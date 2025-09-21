package com.claudistack.blog.controllers;
import com.claudistack.blog.dtos.category.CategoryDto;
import com.claudistack.blog.dtos.category.RequestCategory;
import com.claudistack.blog.mappers.CategoryMapper;
import com.claudistack.blog.services.CategoryService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/categories")
@AllArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @GetMapping
    public ResponseEntity<List<CategoryDto>> fetchAllCategories() {
        List<CategoryDto> categoryDos = new ArrayList<>();
        categoryService.getCategories().forEach(category -> {
            CategoryDto categoryDto = categoryMapper.toCategoryDto(category);
            categoryDos.add(categoryDto);
        });
        return ResponseEntity.ok().body(categoryDos);
    }
    @GetMapping("{id}")
    public ResponseEntity<CategoryDto> fetchCategoryById(@PathVariable long id) {
        return ResponseEntity.ok().body(categoryMapper.toCategoryDto(categoryService.getCategory(id)));
    }
    @PostMapping("")
    public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody RequestCategory requestCategory) {
        var category = categoryService.createCategory(requestCategory.getName());
        return new ResponseEntity<>(categoryMapper.toCategoryDto(category), HttpStatus.CREATED);
    }
    @PutMapping("{id}")
    public ResponseEntity<CategoryDto> updateCategory(@PathVariable long id, @Valid @RequestBody RequestCategory requestCategory) {
        var category = categoryService.updateCategory(id, requestCategory.getName());
        return new ResponseEntity<>(categoryMapper.toCategoryDto(category), HttpStatus.OK);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable long id) {
        categoryService.deleteCategory(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

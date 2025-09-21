package com.claudistack.blog.mappers;

import com.claudistack.blog.dtos.category.CategoryDto;
import com.claudistack.blog.entities.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryDto toCategoryDto(Category category);
}

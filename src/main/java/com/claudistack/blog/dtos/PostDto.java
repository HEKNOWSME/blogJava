package com.claudistack.blog.dtos;
import com.claudistack.blog.dtos.category.CategoryDto;
import com.claudistack.blog.dtos.user.UserDto;
import lombok.Data;

import java.util.Set;

@Data
public class PostDto {
    private Long id;
    private String title;
    private String content;
    private String image;
    private int likes;
    private UserDto user;
    private Set<CategoryDto> categories;
}

package com.claudistack.blog.dtos.category;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RequestCategory {
    @NotBlank(message = "Category Name is Required")
    private String name;
}

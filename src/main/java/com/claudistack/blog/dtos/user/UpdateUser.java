package com.claudistack.blog.dtos.user;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateUser {
    @NotBlank(message = "Email Is required!")
    private String email;
}

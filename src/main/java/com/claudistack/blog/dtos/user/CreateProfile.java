package com.claudistack.blog.dtos.user;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class CreateProfile {
    @NotBlank(message = "City is Required")
    private String city;

    @NotBlank(message = "Phone Is required")
    @Length(max = 12, message = "Phone Should be 12 numbers long")
    private String phone;
}

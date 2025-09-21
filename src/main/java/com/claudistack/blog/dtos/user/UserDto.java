package com.claudistack.blog.dtos.user;

import com.claudistack.blog.dtos.ProfileDto;
import lombok.Data;

@Data
public class UserDto {
    private long id;
    private String email;
    private ProfileDto profile;
}

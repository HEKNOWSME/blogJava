package com.claudistack.blog.mappers;

import com.claudistack.blog.dtos.user.UserDto;
import com.claudistack.blog.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toUserDto(User user);
}

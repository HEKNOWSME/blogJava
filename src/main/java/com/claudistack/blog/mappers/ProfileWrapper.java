package com.claudistack.blog.mappers;

import com.claudistack.blog.dtos.ProfileDto;
import com.claudistack.blog.entities.Profile;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProfileWrapper {
    ProfileDto toDto(Profile profile);
}

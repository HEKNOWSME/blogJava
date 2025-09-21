package com.claudistack.blog.mappers;

import com.claudistack.blog.dtos.PostDto;
import com.claudistack.blog.entities.Post;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PostMapper {
    PostDto toPostDto(Post post);
}

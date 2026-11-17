package com.solaces_rest_gql.post;

import com.solaces_rest_gql.post.dtos.CreatePostRequest;
import com.solaces_rest_gql.post.dtos.PostDto;
import com.solaces_rest_gql.post.dtos.PostUserDto;
import com.solaces_rest_gql.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PostMapper {
    @Mapping(source = "user", target = "postUserDto")
    PostDto toDto(Post post);
    List<PostDto> toDto(List<Post> posts);
    User toEntity(PostUserDto postUserDto);
    Post toEntity(CreatePostRequest createPostRequest);
}

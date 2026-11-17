package com.solaces_rest_gql.post.dtos;

import lombok.Data;

import java.util.List;

@Data
public class GetPostsRequest {
    private List<PostUserDto> postUserDto;
}

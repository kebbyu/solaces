package com.solaces_rest_gql.post.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@AllArgsConstructor
@Data
public class PostDto {
    private Long id;
    private String body;
    @JsonProperty("user")
    private PostUserDto postUserDto;
    private LocalDateTime createdAt;
}

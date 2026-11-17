package com.solaces_rest_gql.post.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PostUserDto {
    @NotNull(message = "User ID is required")
    private Long id;
}

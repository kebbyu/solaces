package com.solaces_rest_gql.post.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdatePostRequest {
    @NotBlank(message="Body is required")
    @Size(max=255, message="Body must be less than 255 characters")
    private String body;
}

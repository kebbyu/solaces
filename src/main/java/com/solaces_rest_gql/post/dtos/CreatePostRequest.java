package com.solaces_rest_gql.post.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreatePostRequest {
    @NotBlank(message="Body is required")
    @Size(max=255, message="Body must be less than 255 characters")
    private String body;
    @JsonProperty("user")
    @NotNull(message = "User is required") // Use @NotNull for objects
    @Valid
    private PostUserDto postUserDto;
}

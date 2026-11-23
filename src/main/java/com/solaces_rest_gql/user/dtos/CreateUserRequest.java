package com.solaces_rest_gql.user.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateUserRequest {
    @NotBlank(message="Username is required")
    @Size(max=255, message="Username must be less than 255 characters")
    String username;
    @NotBlank(message="Password is required")
    @Size(min=8, max=255, message="Password must be between 8-255 characters")
    String password;
    @NotBlank(message="Email is required")
    @Size(max=255, message="Email must be less than 255 characters")
    @Email
    String email;
}

package com.solaces_rest_gql.user.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateUserRequest {
    @NotNull(message="Missing name")
    String username;
    @NotNull(message="Missing password")
    String password;
    @NotNull(message="Missing email")
    String email;
}

package com.solaces_rest_gql.connection.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ConnectionUserDto {
    @NotNull(message = "User ID is required")
    private Long id;
}

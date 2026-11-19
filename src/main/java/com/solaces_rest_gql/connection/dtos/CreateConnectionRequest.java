package com.solaces_rest_gql.connection.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateConnectionRequest {
    @NotNull(message = "Missing Follower ID")
    private Long followerId;
    @NotNull(message = "Missing Following ID")
    private Long followingId;
}

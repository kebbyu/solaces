package com.solaces_rest_gql.connection;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class ConnectionDto {
    private Long id;
    private Long followingId;
    private Long followerId;
    private LocalDateTime createdAt;
}

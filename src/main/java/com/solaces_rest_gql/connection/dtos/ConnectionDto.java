package com.solaces_rest_gql.connection.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class ConnectionDto {
    private Long id;
    private ConnectionUserDto follower;
    private ConnectionUserDto following;
    private LocalDateTime createdAt;
}

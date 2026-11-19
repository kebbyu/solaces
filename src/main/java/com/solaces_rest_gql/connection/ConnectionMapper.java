package com.solaces_rest_gql.connection;

import com.solaces_rest_gql.connection.dtos.ConnectionDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ConnectionMapper {
    ConnectionDto toDto(Connection connection);
}

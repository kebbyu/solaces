package com.solaces_rest_gql.connection;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ConnectionMapper {
    ConnectionDto toDto(Connection connection);
}

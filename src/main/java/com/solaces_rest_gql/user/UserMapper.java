package com.solaces_rest_gql.user;

import com.solaces_rest_gql.user.dtos.CreateUserRequest;
import com.solaces_rest_gql.user.dtos.UpdateUserRequest;
import com.solaces_rest_gql.user.dtos.UserDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(CreateUserRequest request);
    void update(UpdateUserRequest request, @MappingTarget User user);
}

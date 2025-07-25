package com.example.ecommerce_api.mappers;

import com.example.ecommerce_api.dtos.RegisterUserRequest;
import com.example.ecommerce_api.dtos.UpdateUserRequest;
import com.example.ecommerce_api.dtos.UserDto;
import com.example.ecommerce_api.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(RegisterUserRequest request);
    void update(UpdateUserRequest request, @MappingTarget User user);
}

package com.example.ecommerce_api.mappers;

import com.example.ecommerce_api.dtos.RegisterUserRequest;
import com.example.ecommerce_api.dtos.UserDto;
import com.example.ecommerce_api.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(RegisterUserRequest request);
}

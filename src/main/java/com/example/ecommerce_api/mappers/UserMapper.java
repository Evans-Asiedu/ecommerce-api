package com.example.ecommerce_api.mappers;

import com.example.ecommerce_api.dtos.ChangePasswordRequest;
import com.example.ecommerce_api.dtos.RegisterUserRequest;
import com.example.ecommerce_api.dtos.UserDto;
import com.example.ecommerce_api.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(RegisterUserRequest request);
    void update(ChangePasswordRequest request, @MappingTarget User user);
}

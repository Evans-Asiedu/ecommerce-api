package com.example.ecommerce_api.mappers;

import com.example.ecommerce_api.dtos.CartDto;
import com.example.ecommerce_api.entities.Cart;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CartMapper {
    CartDto toDto(Cart cart);
}

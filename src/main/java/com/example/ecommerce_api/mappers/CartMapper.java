package com.example.ecommerce_api.mappers;

import com.example.ecommerce_api.dtos.CartDto;
import com.example.ecommerce_api.dtos.CartItemDto;
import com.example.ecommerce_api.entities.Cart;
import com.example.ecommerce_api.entities.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartMapper {
    @Mapping(target = "totalPrice", expression = "java(cart.getTotalPrice())")
    CartDto toDto(Cart cart);

    @Mapping(target = "totalPrice", expression = "java(cartItem.getTotalPrice())")
    CartItemDto toDto(CartItem cartItem);
}

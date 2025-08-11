package com.example.ecommerce_api.mappers;

import com.example.ecommerce_api.dtos.OrderDto;
import com.example.ecommerce_api.entities.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderDto toDto(Order order);
}

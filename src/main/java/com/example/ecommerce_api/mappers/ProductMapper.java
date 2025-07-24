package com.example.ecommerce_api.mappers;

import com.example.ecommerce_api.dtos.ProductDto;
import com.example.ecommerce_api.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(source = "category.id", target = "categoryId")
    ProductDto toDto(Product product);
}

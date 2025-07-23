package com.example.ecommerce_api.repositories;

import com.example.ecommerce_api.entities.Category;
import org.springframework.data.repository.CrudRepository;

public interface CategoryRepository extends CrudRepository<Category, Byte> {
}
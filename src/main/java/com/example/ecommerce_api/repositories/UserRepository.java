package com.example.ecommerce_api.repositories;

import com.example.ecommerce_api.entities.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {
}

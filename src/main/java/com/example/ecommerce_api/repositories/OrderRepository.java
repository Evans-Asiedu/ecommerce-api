package com.example.ecommerce_api.repositories;

import com.example.ecommerce_api.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}

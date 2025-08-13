package com.example.ecommerce_api.services;

import com.example.ecommerce_api.auth.AuthService;
import com.example.ecommerce_api.dtos.OrderDto;
import com.example.ecommerce_api.exceptions.OrderNotFoundException;
import com.example.ecommerce_api.mappers.OrderMapper;
import com.example.ecommerce_api.repositories.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class OrderService {
    private final AuthService authService;
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public List<OrderDto> getAllOrders(){
        var user = authService.getCurrentUser();
        var orders = orderRepository.getOrdersByCustomer(user);
        return orders.stream().map(orderMapper::toDto).toList();
    }

    public OrderDto getOrder(Long orderId){
        var order = orderRepository
                .getOrderWithItems(orderId)
                .orElseThrow(OrderNotFoundException::new);

        var user = authService.getCurrentUser();
        if(!order.isPlacedBy(user)){
            throw new AccessDeniedException("You don't have access to this order");

        }

        return orderMapper.toDto(order);
    }
}

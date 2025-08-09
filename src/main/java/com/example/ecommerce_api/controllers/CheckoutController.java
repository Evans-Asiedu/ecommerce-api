package com.example.ecommerce_api.controllers;

import com.example.ecommerce_api.dtos.CheckoutRequest;
import com.example.ecommerce_api.dtos.CheckoutResponse;
import com.example.ecommerce_api.entities.Order;
import com.example.ecommerce_api.entities.OrderItem;
import com.example.ecommerce_api.entities.OrderStatus;
import com.example.ecommerce_api.repositories.CartRepository;
import com.example.ecommerce_api.repositories.OrderRepository;
import com.example.ecommerce_api.services.AuthService;
import com.example.ecommerce_api.services.CartService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.aspectj.weaver.ast.Or;
import org.hibernate.engine.spi.Resolution;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/checkout")
public class CheckoutController {
    private final CartRepository cartRepository;
    private final AuthService authService;
    private final OrderRepository orderRepository;
    private final CartService cartService;


    @PostMapping
    public ResponseEntity<?> checkout(
           @Valid @RequestBody CheckoutRequest request
    ){
       var cart = cartRepository.getCartWithItems(request.getCartId()).orElse(null);
       if(cart == null){
           return ResponseEntity.badRequest().body(
                   Map.of("error", "Cart not found")
           );
       }

       if(cart.getItems().isEmpty()){
           return ResponseEntity.badRequest().body(
                   Map.of("error", "Cart is empty")
           );
       }

       var order = new Order();
       order.setTotalPrice(cart.getTotalPrice());
       order.setStatus(OrderStatus.PENDING);
       order.setCustomer(authService.getCurrentUser());

       cart.getItems().forEach(item -> {
           var orderItem = new OrderItem();
           orderItem.setOrder(order);
           orderItem.setProduct(item.getProduct());
           orderItem.setQuantity(item.getQuantity());
           orderItem.setTotalPrice(item.getTotalPrice());
           orderItem.setUnitPrice(item.getProduct().getPrice());
           order.getItems().add(orderItem);
          });

        orderRepository.save(order);

        cartService.clearCart(cart.getId());

        return ResponseEntity.ok(new CheckoutResponse(order.getId()));
    }
}

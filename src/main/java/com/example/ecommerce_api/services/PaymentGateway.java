package com.example.ecommerce_api.services;

import com.example.ecommerce_api.entities.Order;

public interface PaymentGateway {
    CheckoutSession createCheckoutSession(Order order);
}

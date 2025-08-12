package com.example.ecommerce_api.exceptions;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class PaymentException extends RuntimeException{
    public PaymentException(String message){
        super(message);
    }
}

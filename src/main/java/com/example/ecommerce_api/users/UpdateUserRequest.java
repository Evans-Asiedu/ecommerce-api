package com.example.ecommerce_api.users;

import lombok.Data;

@Data
public class UpdateUserRequest {
    public String name;
    public String email;
}

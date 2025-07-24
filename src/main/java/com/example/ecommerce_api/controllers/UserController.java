package com.example.ecommerce_api.controllers;

import com.example.ecommerce_api.dtos.UserDto;
import com.example.ecommerce_api.entities.User;
import com.example.ecommerce_api.mappers.UserMapper;
import com.example.ecommerce_api.repositories.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Setter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor

@RestController
@RequestMapping("/users")
public class UserController {
    private UserRepository userRepository;
    private UserMapper userMapper;

    @GetMapping("")
    public Iterable<UserDto> getAllUsers(){
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id){
        var user = userRepository.findById(id).orElse(null);
        if(user == null)
            return ResponseEntity.notFound().build();

        var userDto = new UserDto(user.getId(), user.getName(), user.getEmail());

        return ResponseEntity.ok(userMapper.toDto(user));
    }
}

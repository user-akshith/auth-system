package com.example.auth_system.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.auth_system.dto.AuthResponse;
import com.example.auth_system.dto.LoginRequest;
import com.example.auth_system.dto.RegisterRequest;
import com.example.auth_system.entity.User;
import com.example.auth_system.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repository;
    private final BCryptPasswordEncoder encoder;

    public AuthResponse register(RegisterRequest request){
        if(repository.findByEmail(request.getEmail()).isPresent()){
            return new AuthResponse("User already exists!");
        }
        User user = User.builder().email(request.getEmail()).password(encoder.encode(request.getPassword())).role("USER").build();
        repository.save(user);
        return new AuthResponse("Registration successfull!");
    }

    public AuthResponse login(LoginRequest request){
        User user = repository.findByEmail(request.getEmail()).orElse(null);

        if(user == null)
            return  new AuthResponse("User not found!");

        boolean match  = encoder.matches(request.getPassword(), user.getPassword());

        return  new AuthResponse(match?"Login Successfull":"Invalid Password");
    }
}
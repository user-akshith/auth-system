package com.example.auth_system.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
}

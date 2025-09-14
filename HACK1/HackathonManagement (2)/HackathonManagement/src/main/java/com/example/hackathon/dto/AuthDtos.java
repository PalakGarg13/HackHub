package com.example.hackathon.dto;

import com.example.hackathon.entity.User;

public class AuthDtos {
    public static class RegisterRequest {
        public String name;
        public String email;
        public String password;
        public User.Role role;
    }
    public static class LoginRequest {
        public String email;
        public String password;
    }
    public static class AuthResponse {
        public String token;
        public AuthResponse(String token){ this.token = token; }
    }
}

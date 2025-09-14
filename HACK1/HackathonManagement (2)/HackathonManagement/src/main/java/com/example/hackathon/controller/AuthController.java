package com.example.hackathon.controller;
import org.springframework.web.bind.annotation.CrossOrigin; // ← Add this import
import com.example.hackathon.dto.AuthDtos;
import com.example.hackathon.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*", allowedHeaders = "*") // ← Add this line
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService){ this.authService = authService; }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthDtos.RegisterRequest req){
        authService.register(req);
        Map<String, String> response = new HashMap<>();
        response.put("message", "User registered successfully");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthDtos.AuthResponse> login(@RequestBody AuthDtos.LoginRequest req){
        String token = authService.login(req);
        return ResponseEntity.ok(new AuthDtos.AuthResponse(token));
    }
}



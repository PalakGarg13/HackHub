package com.example.hackathon.service;

import com.example.hackathon.dto.AuthDtos;
import com.example.hackathon.entity.User;
import com.example.hackathon.repository.UserRepository;
import com.example.hackathon.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder,
                       JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public void register(AuthDtos.RegisterRequest req) {
        // 1. Check if email exists
        if(userRepository.existsByEmail(req.email)) {
            throw new RuntimeException("Email already registered");
        }

        // 2. Create user
        User u = new User();
        u.setName(req.name);
        u.setEmail(req.email);
        u.setPassword(passwordEncoder.encode(req.password));

        // 3. Set role safely
        if ("STUDENT".equalsIgnoreCase(String.valueOf(req.role))) {
            u.setRole(User.Role.STUDENT);
        } else if ("ORGANIZER".equalsIgnoreCase(String.valueOf(req.role))) {
            u.setRole(User.Role.ORGANIZER);
        } else if ("JUDGE".equalsIgnoreCase(String.valueOf(req.role))) {
            u.setRole(User.Role.JUDGE);
        } else {
            u.setRole(User.Role.STUDENT); // fallback default
        }

        // 4. Save user
        userRepository.save(u);
    }


    public String login(AuthDtos.LoginRequest req) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.email, req.password)
        );
        User user = userRepository.findByEmail(req.email).orElseThrow();
        return jwtService.generateToken(user);
    }
}

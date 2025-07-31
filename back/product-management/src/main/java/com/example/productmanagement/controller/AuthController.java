package com.example.productmanagement.controller;

import com.example.productmanagement.dto.CreateAccountRequest;
import com.example.productmanagement.dto.LoginRequest;
import com.example.productmanagement.dto.TokenResponse;
import com.example.productmanagement.entity.User;
import com.example.productmanagement.service.UserService;
import com.example.productmanagement.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping("/account")
    public ResponseEntity<?> createAccount(@Valid @RequestBody CreateAccountRequest request) {
        try {
            User user = userService.createUser(
                request.getUsername(),
                request.getFirstname(),
                request.getEmail(),
                request.getPassword()
            );
            return ResponseEntity.ok().body("Account created successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PostMapping("/token")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        try {
            User user = userService.findByEmail(request.getEmail());
            if (user == null) {
                return ResponseEntity.badRequest().body("Invalid email or password");
            }
            
            if (!userService.validatePassword(user, request.getPassword())) {
                return ResponseEntity.badRequest().body("Invalid email or password");
            }
            
            String token = jwtUtil.generateToken(user.getEmail());
            return ResponseEntity.ok(new TokenResponse(token));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Authentication failed");
        }
    }
}
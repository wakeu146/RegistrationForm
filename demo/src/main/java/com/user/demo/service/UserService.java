package com.user.demo.service;

import com.user.demo.dto.AuthResponse;
import com.user.demo.dto.LoginRequest;
import com.user.demo.dto.RegisterRequest;
import com.user.demo.entity.User;
import com.user.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public AuthResponse register(RegisterRequest request) {
        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            return new AuthResponse("Email already registered", false);
        }
        
        // Create new user
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        
        // Save user
        User savedUser = userRepository.save(user);
        
        AuthResponse response = new AuthResponse("Registration successful!", true);
        response.setUserId(savedUser.getId());
        response.setEmail(savedUser.getEmail());
        return response;
    }
    
    public AuthResponse login(LoginRequest request) {
        // Find user by email
        User user = userRepository.findByEmail(request.getEmail())
                .orElse(null);
        
        if (user == null) {
            return new AuthResponse("Email not found", false);
        }
        
        // Check password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return new AuthResponse("Invalid password", false);
        }
        
        AuthResponse response = new AuthResponse("Login successful!", true);
        response.setUserId(user.getId());
        response.setEmail(user.getEmail());
        return response;
    }
}


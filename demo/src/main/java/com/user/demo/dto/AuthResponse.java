package com.user.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String message;
    private boolean success;
    private Long userId;
    private String email;
    
    public AuthResponse(String message, boolean success) {
        this.message = message;
        this.success = success;
    }
}


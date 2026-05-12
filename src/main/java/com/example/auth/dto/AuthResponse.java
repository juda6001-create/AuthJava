package com.example.auth.dto;

public class AuthResponse {
    private final String message;
    private final String email;

    public AuthResponse(String message, String email) {
        this.message = message;
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public String getEmail() {
        return email;
    }
}

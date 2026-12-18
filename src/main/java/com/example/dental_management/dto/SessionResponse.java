package com.example.dental_management.dto;

import java.util.List;

public class SessionResponse {

    private String email;
    private List<String> roles;
    private long expiresAt;

    public SessionResponse(String email, List<String> roles, long expiresAt) {
        this.email = email;
        this.roles = roles;
        this.expiresAt = expiresAt;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getRoles() {
        return roles;
    }

    public long getExpiresAt() {
        return expiresAt;
    }
}
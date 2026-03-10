package com.shahsecurity.securitysystem.dto.response;

import java.time.LocalDateTime;

public class UserResponse {
    public Long id;
    public String username;
    public String role;
    public boolean blocked;
    public int failedAttempts;
    public LocalDateTime createdAt;
    public LocalDateTime lastLogin;
}
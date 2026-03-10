package com.shahsecurity.securitysystem.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users") // НЕ "user" (это зарезервированное слово во многих БД)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 80)
    private String username;

    @Column(nullable = false, length = 20)
    private String role; // USER / ADMIN

    @Column(nullable = false, length = 64)
    private String pin;

    private boolean blocked = false;

    @Column(name = "failed_attempts")
    private int failedAttempts = 0;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    public User() {
    }

    public User(String username, String role, String pin) {
        this.username = username;
        this.role = role;
        this.pin = pin;
        this.createdAt = LocalDateTime.now();
        this.blocked = false;
        this.failedAttempts = 0;
    }

    // ===== getters/setters =====
    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    public String getPin() {
        return pin;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getLastLogin() {
        return lastLogin;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public void setFailedAttempts(int failedAttempts) {
        this.failedAttempts = failedAttempts;
    }

    public void setLastLogin(LocalDateTime lastLogin) {
        this.lastLogin = lastLogin;
    }
}
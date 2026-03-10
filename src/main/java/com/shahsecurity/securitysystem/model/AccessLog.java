package com.shahsecurity.securitysystem.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "access_logs")
public class AccessLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private String ip;

    // LOGIN / ADMIN / SYSTEM
    private String eventType;

    // SUCCESS / FAIL / BLOCKED / ATTEMPT
    private String result;

    @Column(length = 500)
    private String details;

    private LocalDateTime timestamp = LocalDateTime.now();

    public AccessLog() {
    }

    public AccessLog(Long userId, String eventType, String result, String details, String ip) {
        this.userId = userId;
        this.eventType = eventType;
        this.result = result;
        this.details = details;
        this.ip = ip;
        this.timestamp = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public String getIp() {
        return ip;
    }

    public String getEventType() {
        return eventType;
    }

    public String getResult() {
        return result;
    }

    public String getDetails() {
        return details;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
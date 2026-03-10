package com.shahsecurity.securitysystem.dto.response;

import java.time.LocalDateTime;

public class AccessLogResponse {
    public Long id;
    public Long userId;
    public String ip;
    public String eventType;
    public String result;
    public String details;
    public LocalDateTime timestamp;
}
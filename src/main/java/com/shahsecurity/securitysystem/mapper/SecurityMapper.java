package com.shahsecurity.securitysystem.mapper;

import com.shahsecurity.securitysystem.dto.response.AccessLogResponse;
import com.shahsecurity.securitysystem.dto.response.UserResponse;
import com.shahsecurity.securitysystem.model.AccessLog;
import com.shahsecurity.securitysystem.model.User;

public class SecurityMapper {

    public static UserResponse toUserResponse(User u) {
        UserResponse r = new UserResponse();
        r.id = u.getId();
        r.username = u.getUsername();
        r.role = u.getRole();
        r.blocked = u.isBlocked();
        r.failedAttempts = u.getFailedAttempts();
        r.createdAt = u.getCreatedAt();
        r.lastLogin = u.getLastLogin();
        return r;
    }

    public static AccessLogResponse toLogResponse(AccessLog l) {
        AccessLogResponse r = new AccessLogResponse();
        r.id = l.getId();
        r.userId = l.getUserId();
        r.ip = l.getIp();
        r.eventType = l.getEventType();
        r.result = l.getResult();
        r.details = l.getDetails();
        r.timestamp = l.getTimestamp();
        return r;
    }
}
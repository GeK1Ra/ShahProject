package com.shahsecurity.securitysystem.spec;

import com.shahsecurity.securitysystem.model.AccessLog;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class LogSpecs {

    public static Specification<AccessLog> userIdEq(Long userId) {
        return (root, query, cb) -> {
            if (userId == null) {
                return cb.conjunction();
            }
            return cb.equal(root.get("userId"), userId);
        };
    }

    public static Specification<AccessLog> eventTypeEq(String eventType) {
        return (root, query, cb) -> {
            if (eventType == null || eventType.isBlank()) {
                return cb.conjunction();
            }
            return cb.equal(
                    cb.upper(root.get("eventType")),
                    eventType.trim().toUpperCase());
        };
    }

    public static Specification<AccessLog> resultEq(String result) {
        return (root, query, cb) -> {
            if (result == null || result.isBlank()) {
                return cb.conjunction();
            }
            return cb.equal(
                    cb.upper(root.get("result")),
                    result.trim().toUpperCase());
        };
    }

    public static Specification<AccessLog> ipEq(String ip) {
        return (root, query, cb) -> {
            if (ip == null || ip.isBlank()) {
                return cb.conjunction();
            }
            return cb.equal(root.get("ip"), ip.trim());
        };
    }

    public static Specification<AccessLog> from(LocalDateTime from) {
        return (root, query, cb) -> {
            if (from == null) {
                return cb.conjunction();
            }
            return cb.greaterThanOrEqualTo(root.get("timestamp"), from);
        };
    }

    public static Specification<AccessLog> to(LocalDateTime to) {
        return (root, query, cb) -> {
            if (to == null) {
                return cb.conjunction();
            }
            return cb.lessThanOrEqualTo(root.get("timestamp"), to);
        };
    }
}
package com.shahsecurity.securitysystem.spec;

import com.shahsecurity.securitysystem.model.User;
import org.springframework.data.jpa.domain.Specification;

public class UserSpecs {

    public static Specification<User> usernameLike(String q) {
        return (root, query, cb) -> {
            if (q == null || q.isBlank())
                return cb.conjunction();
            String like = "%" + q.trim().toLowerCase() + "%";
            return cb.like(cb.lower(root.get("username")), like);
        };
    }

    public static Specification<User> roleEq(String role) {
        return (root, query, cb) -> {
            if (role == null || role.isBlank())
                return cb.conjunction();
            return cb.equal(cb.upper(root.get("role")), role.trim().toUpperCase());
        };
    }

    public static Specification<User> blockedEq(Boolean blocked) {
        return (root, query, cb) -> blocked == null ? cb.conjunction() : cb.equal(root.get("blocked"), blocked);
    }
}
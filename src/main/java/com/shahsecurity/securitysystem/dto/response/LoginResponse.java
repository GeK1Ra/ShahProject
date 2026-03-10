package com.shahsecurity.securitysystem.dto.response;

public class LoginResponse {
    public boolean ok;
    public String message;
    public Long id;
    public String username;
    public String role;
    public boolean blocked;

    public static LoginResponse fail(String msg) {
        LoginResponse r = new LoginResponse();
        r.ok = false;
        r.message = msg;
        return r;
    }

    public static LoginResponse ok(Long id, String username, String role, boolean blocked, String msg) {
        LoginResponse r = new LoginResponse();
        r.ok = true;
        r.message = msg;
        r.id = id;
        r.username = username;
        r.role = role;
        r.blocked = blocked;
        return r;
    }
}
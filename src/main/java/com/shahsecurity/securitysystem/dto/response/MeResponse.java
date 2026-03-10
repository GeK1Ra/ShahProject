package com.shahsecurity.securitysystem.dto.response;

public class MeResponse {
    public boolean authenticated;
    public Long id;
    public String username;
    public String role;

    public static MeResponse guest() {
        MeResponse r = new MeResponse();
        r.authenticated = false;
        return r;
    }

    public static MeResponse of(Long id, String username, String role) {
        MeResponse r = new MeResponse();
        r.authenticated = true;
        r.id = id;
        r.username = username;
        r.role = role;
        return r;
    }
}
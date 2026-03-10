package com.shahsecurity.securitysystem.controller;

import com.shahsecurity.securitysystem.dto.response.AccessLogResponse;
import com.shahsecurity.securitysystem.dto.response.LoginResponse;
import com.shahsecurity.securitysystem.dto.response.MeResponse;
import com.shahsecurity.securitysystem.dto.response.UserResponse;
import com.shahsecurity.securitysystem.model.AccessLog;
import com.shahsecurity.securitysystem.model.User;
import com.shahsecurity.securitysystem.service.SecurityService;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class SecurityController {

    private final SecurityService service;

    public SecurityController(SecurityService service) {
        this.service = service;
    }

    @PostConstruct
    public void init() {
        service.ensureAdminExists();
    }

    private String ip(HttpServletRequest req) {
        return req.getRemoteAddr();
    }

    private Long sessionUserId(HttpSession session) {
        Object v = session.getAttribute("uid");
        if (v instanceof Long l)
            return l;
        if (v instanceof Integer i)
            return i.longValue();
        return null;
    }

    private String sessionUsername(HttpSession session) {
        Object v = session.getAttribute("uname");
        return v == null ? null : v.toString();
    }

    private String sessionRole(HttpSession session) {
        Object v = session.getAttribute("role");
        return v == null ? null : v.toString();
    }

    // ===== AUTH (старый endpoint под твой UI) =====
    @PostMapping("/login")
    public LoginResponse login(@RequestParam String username,
            @RequestParam String pin,
            HttpServletRequest req,
            HttpSession session) {
        try {
            User u = service.loginOrThrow(username, pin, ip(req));

            session.setAttribute("uid", u.getId());
            session.setAttribute("uname", u.getUsername());
            session.setAttribute("role", u.getRole());

            return LoginResponse.ok(u.getId(), u.getUsername(), u.getRole(), u.isBlocked(), "OK");
        } catch (Exception e) {
            return LoginResponse.fail(e.getMessage());
        }
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "OK";
    }

    @GetMapping("/me")
    public MeResponse me(HttpSession session) {
        Long id = sessionUserId(session);
        String u = sessionUsername(session);
        String r = sessionRole(session);
        if (id == null || u == null || r == null)
            return MeResponse.guest();
        return MeResponse.of(id, u, r);
    }

    // ===== OLD UI DATA =====
    @GetMapping("/users")
    public List<User> users() {
        return service.getUsers();
    }

    @GetMapping("/logs")
    public List<AccessLog> logs() {
        return service.getLogsOldToNew();
    }

    // ===== ADMIN (старый UI) =====
    @PostMapping("/admin/block")
    public String adminBlock(@RequestParam String adminPin,
            @RequestParam String username,
            HttpServletRequest req,
            HttpSession session) {

        Long adminId = sessionUserId(session);
        String adminUsername = sessionUsername(session);
        String role = sessionRole(session);

        if (adminId == null || adminUsername == null || role == null)
            return "Не авторизован";
        if (!"ADMIN".equalsIgnoreCase(role))
            return "Нет прав (нужен ADMIN)";

        return service.blockUser(adminId, adminUsername, adminPin, username, ip(req));
    }

    @PostMapping("/admin/unblock")
    public String adminUnblock(@RequestParam String adminPin,
            @RequestParam String username,
            HttpServletRequest req,
            HttpSession session) {

        Long adminId = sessionUserId(session);
        String adminUsername = sessionUsername(session);
        String role = sessionRole(session);

        if (adminId == null || adminUsername == null || role == null)
            return "Не авторизован";
        if (!"ADMIN".equalsIgnoreCase(role))
            return "Нет прав (нужен ADMIN)";

        return service.unblockUser(adminId, adminUsername, adminPin, username, ip(req));
    }

    // ===== NEW REST (Pagination / Sorting / Filtering / Searching) =====

    @GetMapping("/v2/users")
    public Page<UserResponse> usersPage(@RequestParam(required = false) String q,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) Boolean blocked,
            Pageable pageable) {
        return service.findUsers(q, role, blocked, pageable);
    }

    @GetMapping("/v2/logs")
    public Page<AccessLogResponse> logsPage(@RequestParam(required = false) Long userId,
            @RequestParam(required = false) String eventType,
            @RequestParam(required = false) String result,
            @RequestParam(required = false) String ip,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to,
            Pageable pageable) {
        return service.findLogs(userId, eventType, result, ip, from, to, pageable);
    }
}
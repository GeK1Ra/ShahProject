package com.shahsecurity.securitysystem.service;

import com.shahsecurity.securitysystem.dto.response.AccessLogResponse;
import com.shahsecurity.securitysystem.dto.response.UserResponse;
import com.shahsecurity.securitysystem.mapper.SecurityMapper;
import com.shahsecurity.securitysystem.model.AccessLog;
import com.shahsecurity.securitysystem.model.User;
import com.shahsecurity.securitysystem.repository.AccessLogRepository;
import com.shahsecurity.securitysystem.repository.UserRepository;
import com.shahsecurity.securitysystem.spec.LogSpecs;
import com.shahsecurity.securitysystem.spec.UserSpecs;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
public class SecurityService {

    private final UserRepository userRepo;
    private final AccessLogRepository logRepo;

    public SecurityService(UserRepository userRepo, AccessLogRepository logRepo) {
        this.userRepo = userRepo;
        this.logRepo = logRepo;
    }

    private String safe(String s) {
        if (s == null)
            return "";
        return s.replace("\n", "").replace("\r", "").trim();
    }

    private int pinLen(String pin) {
        return pin == null ? 0 : pin.length();
    }

    // ===== INIT (создать admin если нет) =====
    public void ensureAdminExists() {
        User admin = userRepo.findByUsernameIgnoreCase("admin").orElse(null);
        if (admin == null) {
            User u = new User("admin", "ADMIN", "9999");
            u.setBlocked(false);
            u.setFailedAttempts(0);
            userRepo.save(u);
        }
    }

    // ===== REGISTER =====
    public User register(String username, String role, String pin) {
        username = safe(username);
        role = safe(role);
        if (role.isEmpty())
            role = "USER";

        if (userRepo.findByUsernameIgnoreCase(username).isPresent()) {
            throw new RuntimeException("Пользователь уже существует");
        }

        User user = new User(username, role.toUpperCase(), pin);
        user.setBlocked(false);
        user.setFailedAttempts(0);
        return userRepo.save(user);
    }

    // ===== LOGIN =====
    public User loginOrThrow(String username, String pin, String ip) {
        username = safe(username);
        ip = safe(ip);

        logRepo.save(new AccessLog(null, "LOGIN", "ATTEMPT",
                "username=" + username + " pinLen=" + pinLen(pin), ip));

        User user = userRepo.findByUsernameIgnoreCase(username).orElse(null);
        if (user == null) {
            logRepo.save(new AccessLog(null, "LOGIN", "FAIL",
                    "username=" + username + " reason=NO_USER", ip));
            throw new RuntimeException("Пользователь не найден");
        }

        if (user.isBlocked()) {
            logRepo.save(new AccessLog(user.getId(), "LOGIN", "BLOCKED",
                    "username=" + username, ip));
            throw new RuntimeException("Пользователь заблокирован");
        }

        if (user.getPin() == null || !user.getPin().equals(pin)) {
            int next = user.getFailedAttempts() + 1;
            user.setFailedAttempts(next);

            if (next >= 3) {
                user.setBlocked(true);
                userRepo.save(user);
                logRepo.save(new AccessLog(user.getId(), "LOGIN", "FAIL",
                        "username=" + username + " reason=WRONG_PIN attempts=3/3 action=USER_BLOCKED", ip));
                throw new RuntimeException("Неверный PIN. Пользователь заблокирован (3 попытки)");
            }

            userRepo.save(user);
            logRepo.save(new AccessLog(user.getId(), "LOGIN", "FAIL",
                    "username=" + username + " reason=WRONG_PIN attempts=" + next + "/3", ip));
            throw new RuntimeException("Неверный PIN (" + next + "/3)");
        }

        user.setFailedAttempts(0);
        user.setLastLogin(LocalDateTime.now());
        userRepo.save(user);

        logRepo.save(new AccessLog(user.getId(), "LOGIN", "SUCCESS",
                "username=" + username, ip));
        return user;
    }

    // ===== ADMIN BLOCK =====
    public String blockUser(Long adminId, String adminUsername, String adminPin, String targetUsername, String ip) {
        adminUsername = safe(adminUsername);
        targetUsername = safe(targetUsername);
        ip = safe(ip);

        User admin = userRepo.findById(adminId).orElse(null);
        if (admin == null)
            return "Сессия недействительна";
        if (!"ADMIN".equalsIgnoreCase(admin.getRole()))
            return "Нет прав (нужен ADMIN)";
        if (admin.isBlocked())
            return "Админ заблокирован";
        if (admin.getPin() == null || !admin.getPin().equals(adminPin))
            return "Неверный PIN админа";

        User target = userRepo.findByUsernameIgnoreCase(targetUsername).orElse(null);
        if (target == null)
            return "Пользователь не найден";

        if ("ADMIN".equalsIgnoreCase(target.getRole()))
            return "Нельзя заблокировать ADMIN";
        if (target.getUsername().equalsIgnoreCase(adminUsername))
            return "Нельзя заблокировать самого себя";

        target.setBlocked(true);
        userRepo.save(target);

        logRepo.save(new AccessLog(admin.getId(), "ADMIN", "SUCCESS",
                "action=BLOCK target=" + targetUsername + " admin=" + adminUsername, ip));

        return "Пользователь заблокирован: " + targetUsername;
    }

    // ===== ADMIN UNBLOCK =====
    public String unblockUser(Long adminId, String adminUsername, String adminPin, String targetUsername, String ip) {
        adminUsername = safe(adminUsername);
        targetUsername = safe(targetUsername);
        ip = safe(ip);

        User admin = userRepo.findById(adminId).orElse(null);
        if (admin == null)
            return "Сессия недействительна";
        if (!"ADMIN".equalsIgnoreCase(admin.getRole()))
            return "Нет прав (нужен ADMIN)";
        if (admin.isBlocked())
            return "Админ заблокирован";
        if (admin.getPin() == null || !admin.getPin().equals(adminPin))
            return "Неверный PIN админа";

        User target = userRepo.findByUsernameIgnoreCase(targetUsername).orElse(null);
        if (target == null)
            return "Пользователь не найден";

        if ("ADMIN".equalsIgnoreCase(target.getRole())) {
            return "ADMIN нельзя разблокировать/блокировать через UI (он должен быть всегда активен)";
        }

        target.setBlocked(false);
        target.setFailedAttempts(0);
        userRepo.save(target);

        logRepo.save(new AccessLog(admin.getId(), "ADMIN", "SUCCESS",
                "action=UNBLOCK target=" + targetUsername + " admin=" + adminUsername, ip));

        return "Пользователь разблокирован: " + targetUsername;
    }

    // ===== LISTS (старые методы под старый UI) =====
    public List<User> getUsers() {
        return userRepo.findAll();
    }

    public List<AccessLog> getLogsOldToNew() {
        return logRepo.findAll().stream()
                .sorted(Comparator.comparing(AccessLog::getTimestamp, Comparator.nullsFirst(Comparator.naturalOrder())))
                .toList();
    }

    // ===== NEW: Pagination + Sorting + Filtering/Search =====

    public Page<UserResponse> findUsers(String q, String role, Boolean blocked, Pageable pageable) {
        Specification<User> spec = Specification
                .where(UserSpecs.usernameLike(q))
                .and(UserSpecs.roleEq(role))
                .and(UserSpecs.blockedEq(blocked));

        return userRepo.findAll(spec, pageable).map(SecurityMapper::toUserResponse);
    }

    public Page<AccessLogResponse> findLogs(Long userId, String eventType, String result, String ip,
            LocalDateTime from, LocalDateTime to,
            Pageable pageable) {

        Specification<AccessLog> spec = Specification
                .where(LogSpecs.userIdEq(userId))
                .and(LogSpecs.eventTypeEq(eventType))
                .and(LogSpecs.resultEq(result))
                .and(LogSpecs.ipEq(ip))
                .and(LogSpecs.from(from))
                .and(LogSpecs.to(to));

        return logRepo.findAll(spec, pageable).map(SecurityMapper::toLogResponse);
    }
}
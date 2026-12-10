
package rw.ihuriroid.prototype.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import rw.ihuriroid.prototype.entity.AuditLog;
import rw.ihuriroid.prototype.entity.User;
import rw.ihuriroid.prototype.repository.UserRepository;
import rw.ihuriroid.prototype.service.AuditService;

@RestController
@RequestMapping("/api")
public class ProfileController {

    private final UserRepository userRepository;
    private final AuditService auditService;

    public ProfileController(
            UserRepository userRepository,
            AuditService auditService) {
        this.userRepository = userRepository;
        this.auditService = auditService;
    }

    @GetMapping("/profile")
    public Map<String, Object> profile(Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        return Map.of(
                "id", user.getId(),
                "fullName", user.getFullName(),
                "email", user.getEmail(),
                "role", user.getRole()
        );
    }

    @GetMapping("/admin/audit")
    public List<AuditLog> getAuditLogs(Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        if (!user.getRole().equals("ADMINISTRATOR")
                && !user.getRole().equals("AUDITOR")) {

            auditService.record(user.getEmail(),
                    "ACCESS_DENIED", "FAILURE");

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You are not authorized to view audit logs");
        }

        return auditService.getAllLogs();
    }
}

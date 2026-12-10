
package rw.ihuriroid.prototype.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import rw.ihuriroid.prototype.dto.LoginRequest;
import rw.ihuriroid.prototype.dto.LoginResponse;
import rw.ihuriroid.prototype.entity.RevokedToken;
import rw.ihuriroid.prototype.repository.RevokedTokenRepository;
import rw.ihuriroid.prototype.security.JwtService;
import rw.ihuriroid.prototype.service.AuditService;
import rw.ihuriroid.prototype.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;
    private final RevokedTokenRepository revokedTokenRepository;
    private final AuditService auditService;

    public AuthController(
            AuthService authService,
            JwtService jwtService,
            RevokedTokenRepository revokedTokenRepository,
            AuditService auditService) {
        this.authService = authService;
        this.jwtService = jwtService;
        this.revokedTokenRepository = revokedTokenRepository;
        this.auditService = auditService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(
            @RequestHeader("Authorization") String header,
            Authentication authentication) {

        String token = header.substring(7);
        String tokenId = jwtService.extractTokenId(token);

        if (!revokedTokenRepository.existsByTokenId(tokenId)) {
            revokedTokenRepository.save(new RevokedToken(tokenId));
        }

        auditService.record(authentication.getName(),
                "LOGOUT", "SUCCESS");

        return ResponseEntity.ok(
                Map.of("message", "Successfully logged out"));
    }
}

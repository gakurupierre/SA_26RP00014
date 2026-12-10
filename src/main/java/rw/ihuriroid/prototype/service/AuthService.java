
package rw.ihuriroid.prototype.service;

import java.time.Instant;
import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import rw.ihuriroid.prototype.dto.LoginRequest;
import rw.ihuriroid.prototype.dto.LoginResponse;
import rw.ihuriroid.prototype.entity.User;
import rw.ihuriroid.prototype.repository.UserRepository;
import rw.ihuriroid.prototype.security.JwtService;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuditService auditService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            AuditService auditService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.auditService = auditService;
    }

    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElse(null);

        if (user == null) {
            auditService.record(request.getEmail(),
                    "LOGIN_FAILURE", "FAILURE");

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid email or password");
        }

        LocalDateTime now = LocalDateTime.now();

        // Check whether the account is locked
        if (user.getLockedUntil() != null) {

            if (now.isBefore(user.getLockedUntil())) {
                auditService.record(user.getEmail(),
                        "LOGIN_FAILURE", "ACCOUNT_LOCKED");

                throw new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Account is locked. Please try again after 15 minutes.");
            }

            // Reset account after lockout period expires
            user.setLockedUntil(null);
            user.setFailedAttempts(0);
        }

        // Check account status and password
        if (!user.isEnabled()
                || !passwordEncoder.matches(
                        request.getPassword(), user.getPassword())) {

            int attempts = user.getFailedAttempts() + 1;
            user.setFailedAttempts(attempts);

            userRepository.save(user);

            auditService.record(user.getEmail(),
                    "LOGIN_FAILURE", "FAILURE");

            // Lock account after five consecutive failures
            if (attempts >= 5) {
                user.setLockedUntil(now.plusMinutes(15));
                userRepository.save(user);

                throw new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Account locked for 15 minutes after five failed login attempts.");
            }

            int remainingAttempts = 5 - attempts;

            String attemptWord = remainingAttempts == 1
                    ? "attempt"
                    : "attempts";

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid email or password. "
                            + remainingAttempts + " " + attemptWord
                            + " remaining before account lock.");
        }

        // Successful login
        user.setFailedAttempts(0);
        user.setLockedUntil(null);
        userRepository.save(user);

        String token = jwtService.generateToken(user);

        auditService.record(user.getEmail(),
                "LOGIN_SUCCESS", "SUCCESS");

        return new LoginResponse(
                token,
                Instant.now().plusMillis(jwtService.getExpiration()));
    }
}

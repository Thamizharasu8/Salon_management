package com.saloon.manage.Controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saloon.manage.DTO.LoginRequest;
import com.saloon.manage.DTO.LoginResponse;
import com.saloon.manage.Entity.User;
import com.saloon.manage.Entity.Worker;
import com.saloon.manage.Repository.UserRepository;
import com.saloon.manage.Repository.WorkerRepository;
import com.saloon.manage.Service.AuthTokenStore;

/**
 * Covers "Login/logout" for all three actors:
 * - Admin and User both live in the User table (distinguished by Role), so
 *   /api/auth/login handles both.
 * - Worker has its own table, so it's checked as a fallback.
 *
 * NOTE: passwords are compared in plain text here, matching the rest of the
 * codebase (no PasswordEncoder is wired up yet). Before going anywhere near
 * production, add Spring Security's BCryptPasswordEncoder for hashing.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WorkerRepository workerRepository;

    @Autowired
    private AuthTokenStore tokenStore;

    // Admin + User login (Role.ADMIN or Role.USER)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (!user.getPassword().equals(request.getPassword())) {
                return ResponseEntity.status(401).body("Invalid email or password");
            }
            if (!Boolean.TRUE.equals(user.getIsActive())) {
                return ResponseEntity.status(403).body("Account is inactive");
            }
            String token = tokenStore.issueToken(user.getRole().name(), user.getId());
            return ResponseEntity.ok(new LoginResponse(token, user.getId(), user.getName(),
                    user.getEmail(), user.getRole().name()));
        }
        return ResponseEntity.status(404).body("No account found with this email");
    }

    // Worker login (separate table)
    @PostMapping("/worker/login")
    public ResponseEntity<?> workerLogin(@RequestBody LoginRequest request) {
        Optional<Worker> workerOpt = workerRepository.findByEmail(request.getEmail());
        if (workerOpt.isEmpty()) {
            return ResponseEntity.status(404).body("No worker account found with this email");
        }
        Worker worker = workerOpt.get();
        if (!worker.getPassword().equals(request.getPassword())) {
            return ResponseEntity.status(401).body("Invalid email or password");
        }
        if (!Boolean.TRUE.equals(worker.getIsActive())) {
            return ResponseEntity.status(403).body("Account is inactive");
        }
        if (!Boolean.TRUE.equals(worker.getIsApproved())) {
            return ResponseEntity.status(403).body("Worker account is pending admin approval");
        }
        String token = tokenStore.issueToken("WORKER", worker.getId());
        return ResponseEntity.ok(new LoginResponse(token, worker.getId(), worker.getName(),
                worker.getEmail(), "WORKER"));
    }

    // Logout for any actor. Body: { "token": "..." }
    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestBody Map<String, String> body) {
        String token = body.get("token");
        if (token == null || !tokenStore.isValid(token)) {
            return ResponseEntity.status(400).body("Invalid or already-expired token");
        }
        tokenStore.invalidate(token);
        return ResponseEntity.ok("Logged out successfully");
    }
}

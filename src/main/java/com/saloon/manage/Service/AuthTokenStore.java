package com.saloon.manage.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

/**
 * Minimal in-memory session store: token -> "ROLE:id".
 * NOTE: This is a simple approach suitable for coursework/demo purposes.
 * It is NOT production-grade auth (tokens are lost on restart, no expiry,
 * no signing). For production, replace with Spring Security + JWT.
 */
@Component
public class AuthTokenStore {

    private final Map<String, String> tokens = new ConcurrentHashMap<>();

    public String issueToken(String role, Long id) {
        String token = UUID.randomUUID().toString();
        tokens.put(token, role + ":" + id);
        return token;
    }

    public boolean isValid(String token) {
        return tokens.containsKey(token);
    }

    public String getPrincipal(String token) {
        return tokens.get(token);
    }

    public void invalidate(String token) {
        tokens.remove(token);
    }
}

package com.mfa.auth;

import com.mfa.auth.service.AuthService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceTest {

    AuthService authService = new AuthService();

    @Test
    void testInvalidLogin() {
        assertThrows(RuntimeException.class, () -> {
            authService.login("wrong", "user");
        });
    }
}
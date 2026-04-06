package com.mfa.auth.controller;

import com.mfa.auth.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {
        return authService.login(username, password);
    }

    @PostMapping("/verify")
    public String verify(@RequestParam String username,
                         @RequestParam String otp) {
        return authService.verifyOtp(username, otp);
    }
}
package com.mfa.auth.service;

import com.mfa.auth.model.User;
import com.mfa.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OtpService otpService;

    public String login(String username, String password) {
        User user = userRepository.findByUsername(username);

        if (user == null || !user.getPassword().equals(password)) {
            throw new RuntimeException("Unauthorized");
        }

        String otp = otpService.generateOtp();
        user.setOtp(otp);

        System.out.println("OTP for user: " + otp); // simulate sending OTP

        return "OTP sent";
    }

    public String verifyOtp(String username, String otp) {
        User user = userRepository.findByUsername(username);

        if (user == null || !otp.equals(user.getOtp())) {
            throw new RuntimeException("Invalid OTP");
        }

        return "Login Successful";
    }
}
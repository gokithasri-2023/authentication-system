package com.mfa.auth.model;

public class User {
    private String username;
    private String password;
    private String otp;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public String getOtp() { return otp; }
    public void setOtp(String otp) { this.otp = otp; }
}
package com.mfa.auth.repository;

import com.mfa.auth.model.User;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class UserRepository {
    private Map<String, User> users = new HashMap<>();

    public UserRepository() {
        users.put("admin", new User("admin", "password123"));
    }

    public User findByUsername(String username) {
        return users.get(username);
    }
}
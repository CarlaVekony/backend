package com.example.vacationPlanner.service;

import java.util.Optional;

import com.example.vacationPlanner.model.User;

public interface UserService {
    User register(User user);
    Optional<User> findByUsernameOrEmail(String identifier);
    boolean authenticate(String identifier, String password);
}

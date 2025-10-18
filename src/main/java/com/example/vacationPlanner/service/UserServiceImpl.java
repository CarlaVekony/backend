package com.example.vacationPlanner.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.vacationPlanner.model.User;
import com.example.vacationPlanner.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User register(User user) {
        // NOTE: No password hashing on purpose (user requested no security).
        return userRepository.save(user);
    }

    @Override
    public Optional<User> findByUsernameOrEmail(String identifier) {
        return userRepository.findByUsernameOrEmail(identifier, identifier);
    }

    @Override
    public boolean authenticate(String identifier, String password) {
        Optional<User> maybe = findByUsernameOrEmail(identifier);
        if (maybe.isEmpty()) return false;
        User u = maybe.get();
        return u.getPassword() != null && u.getPassword().equals(password);
    }
}

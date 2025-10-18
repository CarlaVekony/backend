package com.example.vacationPlanner.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.vacationPlanner.controller.dto.AuthRequest;
import com.example.vacationPlanner.controller.dto.AuthResponse;
import com.example.vacationPlanner.controller.dto.RegisterRequest;
import com.example.vacationPlanner.model.User;
import com.example.vacationPlanner.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest req) {
        // Basic validation
        if (req.getUsername() == null || req.getEmail() == null || req.getPassword() == null) {
            return ResponseEntity.badRequest().body(new AuthResponse(false, "username, email and password are required"));
        }

        // Check if user already exists
        if (userService.findByUsernameOrEmail(req.getUsername()).isPresent() || userService.findByUsernameOrEmail(req.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(new AuthResponse(false, "User with that username or email already exists"));
        }

        User toSave = new User(req.getUsername(), req.getEmail(), req.getPassword());
        userService.register(toSave);

        return ResponseEntity.status(HttpStatus.CREATED).body(new AuthResponse(true, "User registered"));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest req) {
        if (req.getIdentifier() == null || req.getPassword() == null) {
            return ResponseEntity.badRequest().body(new AuthResponse(false, "identifier and password are required"));
        }

        boolean ok = userService.authenticate(req.getIdentifier(), req.getPassword());
        if (!ok) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new AuthResponse(false, "Invalid credentials"));
        }

        return ResponseEntity.ok(new AuthResponse(true, "Login successful"));
    }
}

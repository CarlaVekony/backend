package com.example.vacationPlanner.controller;

import com.google.firebase.auth.FirebaseToken;
import com.example.vacationPlanner.service.FirebaseService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final FirebaseService firebaseService;

    public AuthController(FirebaseService firebaseService) {
        this.firebaseService = firebaseService;
    }

    @PostMapping("/verify")
    public Map<String, Object> verifyToken(@RequestHeader("Authorization") String authHeader) throws Exception {
        String token = authHeader.replace("Bearer ", "");
        FirebaseToken decoded = firebaseService.verifyToken(token);

        Map<String, Object> response = new HashMap<>();
        response.put("uid", decoded.getUid());
        response.put("email", decoded.getEmail());
        response.put("name", decoded.getName());
        return response;
    }
}

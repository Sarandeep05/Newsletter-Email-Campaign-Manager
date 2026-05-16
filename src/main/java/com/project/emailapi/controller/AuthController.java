package com.project.emailapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.project.emailapi.model.User;
import com.project.emailapi.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        return ResponseEntity.ok(service.register(user));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        System.out.println("CONTROLLER HIT");

        String token = service.login(user.getEmail(), user.getPassword());

        System.out.println("TOKEN IN CONTROLLER: " + token);

        return ResponseEntity.ok(token);
    }
}
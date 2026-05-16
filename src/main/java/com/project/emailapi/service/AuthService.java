package com.project.emailapi.service;

import com.project.emailapi.model.User;
import com.project.emailapi.repository.UserRepository;
import com.project.emailapi.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public User register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepo.save(user);
    }

    public String login(String email, String password) {

        System.out.println("LOGIN SERVICE HIT");

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        System.out.println("USER FOUND");

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        System.out.println("PASSWORD MATCHED");

        String token = jwtUtil.generateToken(user.getEmail());

        System.out.println("TOKEN GENERATED: " + token);

        return token;
    }
}
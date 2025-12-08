package com.piyush.rideshare.controller;

import com.piyush.rideshare.dto.AuthRequest;
import com.piyush.rideshare.model.User;
import com.piyush.rideshare.repository.UserRepository;
import com.piyush.rideshare.util.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public User register(@RequestBody AuthRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        // Important: Encode password before saving!
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        return userRepository.save(user);
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody AuthRequest request) {
        // 1. Check if user exists
        User user = userRepository.findByUsername(request.getUsername());

        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }

        // 2. Generate Token
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

        // 3. Return Token
        return Map.of("token", token);
    }
}
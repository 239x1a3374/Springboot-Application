package com.example.chatApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.example.chatApp.config.JwtUtil;
import com.example.chatApp.model.ChatUser;
import com.example.chatApp.repository.ChatUserRepository;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private ChatUserRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody ChatUser user) {

        if (repo.findByUsername(user.getUsername()) != null) {
            return ResponseEntity.badRequest().body("Username already exists");
        }

        user.setPassword(encoder.encode(user.getPassword()));
        repo.save(user);

        return ResponseEntity.ok("Registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody ChatUser user) {

        ChatUser dbUser = repo.findByUsername(user.getUsername());

        if (dbUser == null || 
            !encoder.matches(user.getPassword(), dbUser.getPassword())) {

            return ResponseEntity.status(401).body("Invalid credentials");
        }

        String token = jwtUtil.generateToken(dbUser.getUsername());

        return ResponseEntity.ok(token);
    }
}

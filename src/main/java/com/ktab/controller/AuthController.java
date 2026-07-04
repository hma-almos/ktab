package com.ktab.controller;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ktab.dto.AuthRequest;
import com.ktab.dto.AuthResponse;
import com.ktab.dto.RegisterRequest;
import com.ktab.model.User;
import com.ktab.repo.UserRepository;
import com.ktab.security.JwtUtil;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
//@CrossOrigin(origins = "http://localhost:3000")
//localhost:9030/api/auth/register
public class AuthController {

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private AuthenticationManager authenticationManager; 

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        if (userRepository.findByUserName(request.username()).isPresent()) {
            return ResponseEntity.badRequest().body("Error: username is already in use!");
        }
        User user = new User();
        user.setUserName(request.username());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(request.role().toUpperCase()); 
        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully!");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        System.out.println(request.username());

        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );
        System.out.println(request.password());

        User user = userRepository.findByUserName(request.username()).orElseThrow();
        System.out.println(user.getRole());
        String token = jwtUtil.createToken(user.getUserName(), user.getRole());
        return ResponseEntity.ok(new AuthResponse(token, user.getUserName(), user.getRole(), user.getId()));
    }
}
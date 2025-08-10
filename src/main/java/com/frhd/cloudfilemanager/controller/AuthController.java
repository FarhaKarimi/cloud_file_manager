package com.frhd.cloudfilemanager.controller;

import com.frhd.cloudfilemanager.model.User;
import com.frhd.cloudfilemanager.security.JwtTokenProvider;
import com.frhd.cloudfilemanager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user) {
        userService.register(user);
        return ResponseEntity.ok("ثبت‌نام موفقیت‌آمیز بود.");
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequest request) {
        boolean isValid = userService.validateUser(request.getEmail(), request.getPassword());
        if (isValid) {
            String token = jwtTokenProvider.generateToken(request.getEmail());
            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.status(401).body(Map.of("error", "ایمیل یا رمز عبور اشتباه است"));
    }

    // کلاس داخلی برای دریافت داده ورود
    public static class LoginRequest {
        private String email;
        private String password;

        // Getters and Setters
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}
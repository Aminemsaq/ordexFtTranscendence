package com.ordex.backend.account.api;


import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ordex.backend.account.dto.auth.LoginRequest;
import com.ordex.backend.account.dto.auth.LoginResponse;
import com.ordex.backend.account.service.AuthService;

import jakarta.validation.Valid;


@Tag(name = "Authentication Controller", description = "operations related to authentication")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    AuthService authService;

    public AuthController (AuthService authService) {
        this.authService = authService;
    }
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(null);
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoginResponse> refresh(@CookieValue(name="refreshtoken", required = false) String refreshToken) {
        // read new jwt token
        return ResponseEntity.ok(null);
    }
    
    @PostMapping("/logout")
    public ResponseEntity<?> logout(@CookieValue(name="refreshtoken", required = false) String refreshToken) {
        return ResponseEntity.ok(null);
    }

    @GetMapping("/onboarding")
    public ResponseEntity<?> onboard(@RequestParam String token) {
        return ResponseEntity.ok(token);
    }

}

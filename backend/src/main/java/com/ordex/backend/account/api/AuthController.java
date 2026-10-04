package com.ordex.backend.account.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ordex.backend.account.dto.auth.LoginRequest;
import com.ordex.backend.account.dto.auth.LoginResponse;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(null);
    }

    @PostMapping("refresh")
    public ResponseEntity<LoginResponse> refresh(@CookieValue(name="refreshtoken", required = true) String refreshToken) {
        // read new jwt token
        return ResponseEntity.ok(null);
    }
    
}

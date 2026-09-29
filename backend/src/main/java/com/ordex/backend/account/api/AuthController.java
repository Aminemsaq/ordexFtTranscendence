package com.ordex.backend.account.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ordex.backend.account.dto.LoginRequest;
import com.ordex.backend.category.api.dto.LoginResponse;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("login")
    public ResponseEntity<LoginResponse> login(@Valid LoginRequest request) {
        return ResponseEntity.ok(null);
    }

}

package com.ordex.backend.account.api;


import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ordex.backend.account.dto.auth.LoginRequest;
import com.ordex.backend.account.dto.auth.LoginResponse;
import com.ordex.backend.account.dto.auth.TokenResponse;
import com.ordex.backend.account.service.AuthService;
import com.ordex.backend.common.security.JwtProperties;

import jakarta.validation.Valid;



@Tag(name = "Authentication Controller", description = "operations related to authentication")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtProperties jwtProps;

    public AuthController (AuthService authService, JwtProperties jwtProps) {
        this.authService = authService;
        this.jwtProps = jwtProps;
    }
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        TokenResponse tokenResponse = authService.login(request);
        ResponseCookie cookie = ResponseCookie.from("refreshToken", tokenResponse.refreshToken())
            .httpOnly(true)
            .secure(true)
            .path("/api/auth")
            .maxAge(jwtProps.refreshTokenTtl())
            .sameSite("Lax")
            .build();

        return ResponseEntity.ok()
            .header(HttpHeaders.SET_COOKIE, cookie.toString())
            .body(tokenResponse.res());
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoginResponse> refresh(@CookieValue(name="refreshtoken", required = false) String refreshToken) {
        return ResponseEntity.ok(
            authService.refresh(refreshToken)
        );
    }
    
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@CookieValue(name="refreshtoken", required = false) String refreshToken) {
        authService.logout(refreshToken);
        ResponseCookie cookie = ResponseCookie.from("refreshToken", "")
            .httpOnly(true)
            .secure(true)
            .path("/api/auth")
            .maxAge(0)
            .sameSite("Lax")
            .build();

        return ResponseEntity.noContent()
            .header(HttpHeaders.SET_COOKIE, cookie.toString())
            .build();
    }

    @GetMapping("/onboarding")
    public ResponseEntity<?> onboard(@RequestParam String onboardingToken) {
        return ResponseEntity.ok(onboardingToken);
    }

}

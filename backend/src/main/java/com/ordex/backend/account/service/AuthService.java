package com.ordex.backend.account.service;

import com.ordex.backend.account.dto.auth.LoginRequest;
import com.ordex.backend.account.dto.auth.LoginResponse;
import com.ordex.backend.common.entity.User;
import com.ordex.backend.common.exception.ApiException;
import com.ordex.backend.common.repository.UserRepository;
import com.ordex.backend.common.security.JwtService;

import jakarta.transaction.Transactional;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;
    private final String dummyHash;

    public AuthService(UserRepository userRepo, PasswordEncoder encoder, JwtService jwtService) {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.dummyHash = encoder.encode("/s/s/s/seee");
        this.jwtService = jwtService;
    }

    @Transactional
    public LoginResponse login(LoginRequest req) {
        String identifier = req.username().trim();
        User user = userRepo.findByUsernameIgnoreCaseOrEmailIgnoreCase(identifier, identifier)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "INVALID_CREDENTIALS"));
        String hash = (user != null && user.getPasswordHash() != null) ? user.getPasswordHash() : dummyHash;
        boolean passwordOk = encoder.matches(req.password(), hash);
        if (user == null || !passwordOk || !user.isEnabled() || !user.isOnboarded()) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "INVALID_CREDENTIALS");
        }
        user.setFailedPinAttempts(0);
        user.setPinLocked(false);
        String token = jwtService.generateAccessToken(user.getId(), user.getRole());
        return new LoginResponse(user.getId(), user.getUsername(), user.getEmail(), user.getRole(), token);
    }
}

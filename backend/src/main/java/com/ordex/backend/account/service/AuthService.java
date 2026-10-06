package com.ordex.backend.account.service;

import com.ordex.backend.account.dto.auth.LoginRequest;
import com.ordex.backend.account.dto.auth.LoginResponse;
import com.ordex.backend.account.dto.auth.TokenResponse;
import com.ordex.backend.common.entity.User;
import com.ordex.backend.common.exception.ApiException;
import com.ordex.backend.common.repository.UserRepository;

import jakarta.transaction.Transactional;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepo;
    private final RefreshTokenService refreshTokenService;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;
    private final String dummyHash;

    public AuthService(UserRepository userRepo, RefreshTokenService refreshTokenService, PasswordEncoder encoder, JwtService jwtService) {
        this.userRepo = userRepo;
        this.refreshTokenService = refreshTokenService;
        this.encoder = encoder;
        this.dummyHash = encoder.encode("/s/s/s/seee");
        this.jwtService = jwtService;
    }

    @Transactional
    public TokenResponse login(LoginRequest req) {
        String identifier = req.username().trim();
        User user = userRepo.findByUsernameIgnoreCaseOrEmailIgnoreCase(identifier, identifier)
                .orElse(null);
        String hash = (user != null && user.getPassword() != null) ? user.getPassword() : dummyHash;
        boolean passwordOk = encoder.matches(req.password(), hash);
        if (user == null || !passwordOk || !user.isEnabled() || !user.isOnboarded()) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "INVALID_CREDENTIALS");
        }
        user.setFailedPinAttempts(0);
        user.setPinLocked(false);
        String jwtToken = jwtService.generateAccessToken(user.getId(), user.getRole());
        String refreshToken = refreshTokenService.create(user);

        return new TokenResponse(
            new LoginResponse(user.getId(), user.getUsername(), user.getEmail(), user.getRole(), jwtToken),
            refreshToken
        );
    }

    @Transactional
    public LoginResponse refresh(String refreshToken) {
        User user = refreshTokenService.validateAndGetUser(refreshToken);
        String jwtToken = jwtService.generateAccessToken(user.getId(), user.getRole());
        return new LoginResponse(
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getRole(),
            jwtToken
        );
    }

    public void logout(String refreshToken) {
        refreshTokenService.invalidateToken(refreshToken);
    }


}

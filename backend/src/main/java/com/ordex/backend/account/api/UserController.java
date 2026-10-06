package com.ordex.backend.account.api;

import com.ordex.backend.account.dto.admin.CreateUserRequest;
import com.ordex.backend.account.service.JwtService;
import com.ordex.backend.account.service.UserService;
import com.ordex.backend.common.entity.User;
import com.ordex.backend.common.enums.UserRole;
import com.ordex.backend.common.repository.UserRepository;

import io.jsonwebtoken.Jwts;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@Tag(name = "User Controller", description = "operations related to the User")
public class UserController {

    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final UserService userService;

    public UserController(JwtService jwtService, UserRepository userRepository, UserService userService) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.userService = userService;
    }
    @GetMapping("/")
    public ResponseEntity<String> getAccounts() {
        System.out.println("TestTestTest");
        // System.out.println(jwtService.getSecret().length());
        return ResponseEntity.ok(jwtService.generateAccessToken(Long.valueOf(0), UserRole.CHEF));
    }

    @PostMapping("create")
    public ResponseEntity<?> createAccount(@RequestBody @Valid CreateUserRequest createUserRequest) {
        String tokenSent = userService.createUser(createUserRequest);
        return ResponseEntity.ok("https://localhost:8080/api/auth/onboarding?token=" + tokenSent);
    }
}

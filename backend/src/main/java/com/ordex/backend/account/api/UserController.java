package com.ordex.backend.account.api;

import com.ordex.backend.common.entity.User;
import com.ordex.backend.common.enums.UserRole;
import com.ordex.backend.common.security.JwtService;

import io.jsonwebtoken.Jwts;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@Tag(name = "User Controller", description = "operations related to the User")
public class UserController {

    private final JwtService jwtService;

    public UserController(JwtService jwtService) {
        this.jwtService = jwtService;
    }
    @GetMapping("/")
    public ResponseEntity<String> getAccounts() {
        System.out.println("TestTestTest");
        System.out.println(jwtService.getSecret().length());
        return ResponseEntity.ok(jwtService.generateAccessToken(Long.valueOf(0), UserRole.CHEF));
    }
}

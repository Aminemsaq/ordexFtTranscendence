package com.ordex.backend.account.api;

import com.ordex.backend.common.entity.User;

import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@Tag(name = "User Controller", description = "operations related to the User")
public class UserController {

    @GetMapping("/")
    public ResponseEntity<String> getAccounts() {
        return ResponseEntity.ok("Hola");
    }
}

package com.ordex.backend.account.api;

import com.ordex.backend.common.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class UserController {

    @GetMapping("/")
    public ResponseEntity<String> getAccounts() {
        return ResponseEntity.ok("Hola");
    }
}

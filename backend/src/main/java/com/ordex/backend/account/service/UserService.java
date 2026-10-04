package com.ordex.backend.account.service;

import com.ordex.backend.account.dto.admin.CreateUserRequest;
import com.ordex.backend.account.dto.auth.LoginRequest;
import com.ordex.backend.common.entity.User;
import com.ordex.backend.common.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service 
public class UserService {
    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public String createUser(CreateUserRequest dtoUser) {
        User user = new User();
        user.setEmail(dtoUser.email());
        user.setRole(dtoUser.role());
        userRepo.save(user);

        return "";
    }
}

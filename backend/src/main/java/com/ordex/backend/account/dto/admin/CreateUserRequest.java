package com.ordex.backend.account.dto.admin;


import com.ordex.backend.common.enums.UserRole;

import jakarta.validation.constraints.NotBlank;

public record CreateUserRequest(
    @NotBlank String email,
    @NotBlank String username,
    @NotBlank UserRole role
) {

}

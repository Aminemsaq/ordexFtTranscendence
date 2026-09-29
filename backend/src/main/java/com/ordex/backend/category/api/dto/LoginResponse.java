package com.ordex.backend.category.api.dto;

import com.ordex.backend.common.enums.UserRole;

public record LoginResponse(
    Long id, 
    String username,
    String email,
    UserRole role,
    String accessToken
) {

}

package com.ordex.backend.account.dto.auth;

public record TokenResponse(
    LoginResponse res, 
    String refreshToken
) {

}

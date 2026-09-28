package com.ordex.backend.account.dto;

import jakarta.validation.constraints.NotBlank;

public record SwitchAccountRequest(
    @NotBlank 
    Long userId,

    @NotBlank 
    String pin
) {

}

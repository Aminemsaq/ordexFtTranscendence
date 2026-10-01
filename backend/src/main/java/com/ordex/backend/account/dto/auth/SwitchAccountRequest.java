package com.ordex.backend.account.dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record SwitchAccountRequest(
    @NotBlank Long userId,
    @NotBlank @Pattern(regexp = "\\d{4}") String pin
) {

}

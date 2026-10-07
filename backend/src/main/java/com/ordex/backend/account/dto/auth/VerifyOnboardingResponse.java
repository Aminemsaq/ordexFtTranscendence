package com.ordex.backend.account.dto.auth;

public record VerifyOnboardingResponse(
        boolean requiresPin,
        String onboardingToken
) {
}

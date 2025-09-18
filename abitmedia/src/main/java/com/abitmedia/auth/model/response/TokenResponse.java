package com.abitmedia.auth.model.response;

public record TokenResponse(
        String accessToken,
        String refreshToken
) {
}

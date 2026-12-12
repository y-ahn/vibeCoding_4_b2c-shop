package com.vibecoding.shop.domain.member.dto;

public record TokenResponse(String accessToken, String tokenType) {
    public static TokenResponse bearer(String accessToken) {
        return new TokenResponse(accessToken, "Bearer");
    }
}

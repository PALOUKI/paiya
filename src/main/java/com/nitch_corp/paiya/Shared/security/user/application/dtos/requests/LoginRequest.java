package com.nitch_corp.paiya.Shared.security.user.application.dtos.requests;

public record LoginRequest(
        String email,
        String password
) {
}

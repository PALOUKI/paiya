package com.nitch_corp.paiya.Shared.security.user.application.dtos.responses;

import java.util.UUID;

public record UserResponse(
        UUID trackingId,
        String firstName,
        String lastName,
        String phone,
        String email,
        String role,
        String country,
        boolean actif
) {
}

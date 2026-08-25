package com.nitch_corp.paiya.shared.securite.user.dtos.request;


import jakarta.validation.constraints.Email;
import lombok.Builder;

@Builder
public record LoginRequest(
        @Email
        String email,

        String password
) {}

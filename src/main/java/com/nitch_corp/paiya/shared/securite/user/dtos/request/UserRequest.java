package com.nitch_corp.paiya.shared.securite.user.dtos.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserRequest(

        @NotBlank
        @Size(min = 2, max = 50)
        String firstName,

        @NotBlank
        @Size(min = 2, max = 50)
        String lastName,

        @NotBlank
        @Pattern(
                regexp = "^(\\+?[0-9]{4,15})$",
                message = "Le numéro de téléphone doit être valide (4 à 15 chiffres, optionnel +)"
        )
        String phone,

        @NotBlank
        @Email
        @Size(max = 100)
        String email,

        @NotBlank
        @Size(min = 8, max = 100)
        String password,

        @NotBlank
        @Size(max = 20)
        String role,

        @Size(max = 100)
        String country
) {
}

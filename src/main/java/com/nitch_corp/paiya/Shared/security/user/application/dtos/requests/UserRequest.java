package com.nitch_corp.paiya.Shared.security.user.application.dtos.requests;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserRequest(
        @Size(min = 2, message = "Le prénom doit contenir au moins deux caractères")
        @NotNull(message = "Le prénom est obligatoire")
        String firstName,

        @Size(min = 2, message ="le nom doit contenir au moins deux caractères")
        @NotNull(message = "Le nom est obligatoire")
        String lastName,

        @Pattern(
                regexp = "^(\\+?[0-9]{8,15})$",
                message = "Le numéro de téléphone doit être valide (8 à 15 chiffres, optionnel +)"
        )
        @NotNull(message = "Le numero est obligatoire")
        String phone,

        @Email(message = "Veillez metttre un email valide")
        @NotNull(message = "L'email est obligatoire")
        String email,

        @Size(min = 6, message = "Le mot de passe doit contenir au moins 6 caracteres")
        @NotNull(message = "Le mot de passe est obligatoire")
        String password,

        @Pattern(
                regexp = "USER|ADMIN_EVENT|SUPER_ADMIN",
                flags = Pattern.Flag.CASE_INSENSITIVE,
                message = "Le rôle doit être soit USER, ADMIN, ou SUPER_ADMIN"
        )
        @NotNull(message = "Le rôle est obligatoire")
        String role,

        @NotNull(message = "Le pays est obligatoire")
        String country
) {
}

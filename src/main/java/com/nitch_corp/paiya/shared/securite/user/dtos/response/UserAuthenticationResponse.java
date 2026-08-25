package com.nitch_corp.paiya.shared.securite.user.dtos.response;

import java.util.List;
import java.util.UUID;

public record UserAuthenticationResponse(
        String token,
        String type,
        Long id,
        String firstName,
        String lastName,
        String phone,
        String email,
        String roles,
        List<String> rolesList,
        UUID trackingId,
        boolean actif,
        String country
) {
    public UserAuthenticationResponse(String token,
                                      Long id,
                                      String firstName,
                                      String lastName,
                                      String phone,
                                      String email,
                                      String roles,
                                      List<String> rolesList,
                                      UUID trackingId,
                                      boolean actif,
                                      String country) {
        this(token, "Bearer", id, firstName, lastName, phone, email, roles, rolesList, trackingId, actif, country);
    }
}

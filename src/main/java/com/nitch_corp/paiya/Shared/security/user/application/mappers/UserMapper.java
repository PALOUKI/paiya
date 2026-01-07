package com.nitch_corp.paiya.Shared.security.user.application.mappers;

import com.nitch_corp.paiya.Shared.security.user.application.dtos.requests.UserRequest;
import com.nitch_corp.paiya.Shared.security.user.application.dtos.responses.UserResponse;
import com.nitch_corp.paiya.Shared.security.user.domain.enums.TypeRole;
import com.nitch_corp.paiya.Shared.security.user.domain.models.User;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.UUID;

@Component
public class UserMapper {

    private final PasswordEncoder passwordEncoder;

    public UserMapper(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public User toEntity(UserRequest request){
        if (request == null) {
            throw new IllegalArgumentException("UserRequest ne peut pas être null");
        }
        User user = new User();
        user.setTrackingId(UUID.randomUUID());
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setPhone(request.phone());
        user.setEmail(request.email());
        user.setCountry(request.country());
        user.setPassword(passwordEncoder.encode(request.password()));

        String requestedRole = request.role().toUpperCase();
        user.setRole(TypeRole.valueOf(requestedRole));
        if (requestedRole.equals("ADMIN_EVENT") || requestedRole.equals("SUPER_ADMIN")){
            user.setActif(true);
        } else {
            user.setActif(false);
        }
        return user;
    }

    public UserResponse toResponse(User user){
        if (user == null) {
            throw new IllegalArgumentException("User ne peut pas être null");
        }
        return new UserResponse(
                user.getTrackingId(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhone(),
                user.getEmail(),
                user.getRole().name(),
                user.getCountry(),
                user.isActif()
        );
    }
}

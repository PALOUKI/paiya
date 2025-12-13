package com.nitch_corp.paiya.Shared.security.user.domain.services;

import com.nitch_corp.paiya.Shared.security.user.application.dtos.requests.LoginRequest;
import com.nitch_corp.paiya.Shared.security.user.application.dtos.requests.UserRequest;
import com.nitch_corp.paiya.Shared.security.user.application.dtos.responses.LoginResponse;
import com.nitch_corp.paiya.Shared.security.user.application.dtos.responses.UserResponse;
import com.nitch_corp.paiya.Shared.security.user.infrastructure.repositories.UserRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;


public interface UserService {

    UserResponse createUser(UserRequest request);
    LoginResponse authenticate(LoginRequest request);
    UserResponse getUserByTrackingId(UUID trackingId);
    public UserResponse updateUserEtat(UUID trackingId, boolean etat);
    public void deleteUser(UUID trackingId);
    public List<UserResponse> getAllUsers();

}

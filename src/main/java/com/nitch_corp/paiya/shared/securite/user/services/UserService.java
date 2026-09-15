package com.nitch_corp.paiya.shared.securite.user.services;

import com.nitch_corp.paiya.shared.securite.user.dtos.request.LoginRequest;
import com.nitch_corp.paiya.shared.securite.user.dtos.request.UserRequest;
import com.nitch_corp.paiya.shared.securite.user.dtos.response.UserAuthenticationResponse;
import com.nitch_corp.paiya.shared.securite.user.dtos.response.UserResponse;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserAuthenticationResponse authenticate(LoginRequest loginDTO);
    UserResponse createUser(UserRequest request);
    UserResponse updateUserEtat(UUID trackingId, boolean etat);
    List<UserResponse> getAllUsers();
    List<UserResponse> getUsersByRole(String role);
    void deleteUser(UUID trackingId);

}

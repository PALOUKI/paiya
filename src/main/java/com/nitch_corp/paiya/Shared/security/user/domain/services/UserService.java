package com.nitch_corp.paiya.Shared.security.user.domain.services;

import com.nitch_corp.paiya.Shared.security.user.application.dtos.requests.LoginRequest;
import com.nitch_corp.paiya.Shared.security.user.application.dtos.requests.UserRequest;
import com.nitch_corp.paiya.Shared.security.user.application.dtos.responses.LoginResponse;
import com.nitch_corp.paiya.Shared.security.user.application.dtos.responses.UserResponse;
import com.nitch_corp.paiya.Shared.security.user.infrastructure.repositories.UserRepository;
import org.springframework.stereotype.Component;


public interface UserService {

    UserResponse createUser(UserRequest request);
    LoginResponse authenticate(LoginRequest request);

}

package com.nitch_corp.paiya.Shared.security.user.domain.services.servicesImpl;

import com.nitch_corp.paiya.Shared.security.jwt.JwtService;
import com.nitch_corp.paiya.Shared.security.user.application.dtos.requests.LoginRequest;
import com.nitch_corp.paiya.Shared.security.user.application.dtos.requests.UserRequest;
import com.nitch_corp.paiya.Shared.security.user.application.dtos.responses.LoginResponse;
import com.nitch_corp.paiya.Shared.security.user.application.dtos.responses.UserResponse;
import com.nitch_corp.paiya.Shared.security.user.application.mappers.UserMapper;
import com.nitch_corp.paiya.Shared.security.user.domain.models.User;
import com.nitch_corp.paiya.Shared.security.user.domain.services.UserService;
import com.nitch_corp.paiya.Shared.security.user.infrastructure.repositories.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserResponse createUser(UserRequest request){
        User user = this.userMapper.toEntity(request);
        this.userRepository.save(user);
        return this.userMapper.toResponse(user);
    }

    @Override
    public LoginResponse authenticate(LoginRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.email(),
                            request.password())
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            String token = jwtService.generateJwtToken(authentication);

            User userDetails = (User) authentication.getPrincipal();

            List<String> rolesList = userDetails.getAuthorities()
                    .stream()
                    .map(GrantedAuthority::getAuthority)
                    .toList();

            return new LoginResponse(
                    userDetails.getTrackingId(),
                    token,
                    "Bearer",
                    userDetails.getFirstName(),
                    userDetails.getLastName(),
                    userDetails.getPhone(),
                    userDetails.getEmail(),
                    userDetails.getRole().name(),
                    rolesList,
                    userDetails.getCountry(),
                    userDetails.isActif()
            );

        } catch (BadCredentialsException ex) {
            throw new IllegalArgumentException("Les paramètres de connexion sont incorrects");
        }
    }

}

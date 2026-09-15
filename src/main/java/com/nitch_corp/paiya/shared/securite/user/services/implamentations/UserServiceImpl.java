package com.nitch_corp.paiya.shared.securite.user.services.implamentations;

import com.nitch_corp.paiya.shared.securite.config.TitanEmailConstants;
import com.nitch_corp.paiya.shared.securite.mailling.dto.request.EmailRequest;
import com.nitch_corp.paiya.shared.securite.mailling.service.EmailService;
import com.nitch_corp.paiya.shared.securite.securiteconfig.UserDetailsconf.UserDetailsImpl;
import com.nitch_corp.paiya.shared.securite.securiteconfig.configSecurity.RandomGenerator;
import com.nitch_corp.paiya.shared.securite.securiteconfig.jwt.JwtUtils;
import com.nitch_corp.paiya.shared.securite.user.Mapper.UserMapper;
import com.nitch_corp.paiya.shared.securite.user.dtos.request.LoginRequest;
import com.nitch_corp.paiya.shared.securite.user.dtos.request.UserRequest;
import com.nitch_corp.paiya.shared.securite.user.dtos.response.UserAuthenticationResponse;
import com.nitch_corp.paiya.shared.securite.user.dtos.response.UserResponse;
import com.nitch_corp.paiya.shared.securite.user.entities.User;
import com.nitch_corp.paiya.shared.securite.user.repositories.UserRepository;
import com.nitch_corp.paiya.shared.securite.user.services.UserService;
import com.nitch_corp.paiya.shared.utils.constantSecurities.PasswordGenerator;
import com.nitch_corp.paiya.shared.utils.constantSecurities.PasswordResult;
import com.nitch_corp.paiya.shared.utils.constantSecurities.TypeRole;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final EmailService emailService;
    private final UserMapper userMapper;
    private final RandomGenerator randomGenerator;

    public UserServiceImpl(UserRepository userRepository, JwtUtils jwtUtils, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, EmailService emailService, UserMapper userMapper, RandomGenerator randomGenerator) {
        this.userRepository = userRepository;
        this.jwtUtils = jwtUtils;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.emailService = emailService;
        this.userMapper = userMapper;
        this.randomGenerator = randomGenerator;
    }

    @Override
    public UserAuthenticationResponse authenticate(LoginRequest loginDTO) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginDTO.email(),
                            loginDTO.password())
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            String token = jwtUtils.generateJwtToken(authentication);

            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

            List<String> rolesList = userDetails.getAuthorities()
                    .stream()
                    .map(GrantedAuthority::getAuthority)
                    .toList();

            return new UserAuthenticationResponse(
                    token,
                    userDetails.getId(),
                    userDetails.getFirstName(),
                    userDetails.getLastName(),
                    userDetails.getPhone(),
                    userDetails.getEmail(),
                    userDetails.getRoles(),
                    rolesList,
                    userDetails.getTrackingId(),
                    userDetails.isActif(),
                    userDetails.getCountry()
            );

        } catch (BadCredentialsException ex) {
            throw new IllegalArgumentException("Les paramètres de connexion sont incorrects");
        }
    }

    @Override
    public UserResponse createUser(UserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Cet email est déjà utilisé.");
        }

        User user = new User();

        // Mapping des champs
        user.setTrackingId(UUID.randomUUID());
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setPhone(request.phone());
        user.setEmail(request.email());
        user.setCountry(request.country());

        TypeRole role;
        try {
            role = TypeRole.valueOf(request.role().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            log.error("Rôle invalide: {}", request.role());
            throw new IllegalArgumentException("Le rôle spécifié est invalide. Valeurs possibles: TITAN_ADMIN, ADMIN_EVENT, USER.");
        }
        user.setRole(role);

        if (role == TypeRole.ADMIN_EVENT) {
            user.setActif(false); // Admin event doit être validé par TITAN_ADMIN
        } else {
            user.setActif(true);  // USER et TITAN_ADMIN actifs immédiatement
        }


        // Encoder le mot de passe fourni par l'utilisateur
        user.setPassword(passwordEncoder.encode(request.password()));

        // Sauvegarder l'utilisateur
        user = userRepository.save(user);

        // Envoi email uniquement si Admin Event (demande de validation)
        if (role == TypeRole.ADMIN_EVENT) {
            try {
                EmailRequest emailRequest = buildDefaultEmailRequest(user, request.password());
                emailService.send(emailRequest, TitanEmailConstants.SUBSCRIPTION_TEMPLATE);
            } catch (Exception e) {
                log.warn("Email d'inscription non envoyé (service mail indisponible): {}", e.getMessage());
            }
        }

        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse updateUserEtat(UUID trackingId, boolean etat) {
        User user = userRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("User not found with trackingId: " + trackingId));

        user.setActif(etat);
        user = userRepository.save(user);

        if (user.getRole() == TypeRole.ADMIN_EVENT && etat) {
            try {
                EmailRequest emailRequest = buildDefaultEmailRequest(user, null);
                emailService.send(emailRequest, TitanEmailConstants.EMAIL_TEMPLATE_ACCOUNT_VALIDATION);
            } catch (Exception e) {
                log.warn("Email de validation non envoyé (service mail indisponible): {}", e.getMessage());
            }
        }

        return userMapper.toResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    public List<UserResponse> getUsersByRole(String role) {
        TypeRole typeRole = TypeRole.valueOf(role.toUpperCase());
        return userRepository.findByRole(typeRole).stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteUser(UUID trackingId) {
        User user = userRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("User not found with trackingId: " + trackingId));
        if (user.getRole() == TypeRole.TITAN_ADMIN) {
            throw new IllegalArgumentException("Impossible de supprimer un TITAN_ADMIN");
        }
        userRepository.delete(user);
    }


    private EmailRequest buildDefaultEmailRequest(User user, String password) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return EmailRequest.builder()
                .mailFrom(TitanEmailConstants.EMAIL_FROM)
                .mailTo(user.getEmail())
                .mailCc(TitanEmailConstants.EMAIL_CC)
                .mailBcc(TitanEmailConstants.EMAIL_BCC)
                .mailSubject(TitanEmailConstants.EMAIL_SUBJECT)
                .mailContent(TitanEmailConstants.EMAIL_CONTENT)
                .entreprise(TitanEmailConstants.COMPANY_NAME)
                .contact(TitanEmailConstants.SUPPORT_EMAIL)
                .nom(user.getFirstName() + " " + user.getLastName())
                .username(user.getEmail())
                .password(password)
                .lien(TitanEmailConstants.CONFIRMATION_BASE_URL + user.getTrackingId())
                .build();
    }

    private void sendSubscriptionEmail(EmailRequest emailRequest, String template) {
        try {
            emailService.send(emailRequest, template);
        } catch (Exception e) {
            String errorMessage = "Échec de l'envoi de l'email de confirmation: " + e.getMessage();
            System.err.println(errorMessage);
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de l'envoi de l'email", e);
        }
    }
}

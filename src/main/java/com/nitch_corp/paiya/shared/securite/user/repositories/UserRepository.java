package com.nitch_corp.paiya.shared.securite.user.repositories;

import com.nitch_corp.paiya.shared.securite.user.entities.User;
import com.nitch_corp.paiya.shared.utils.constantSecurities.TypeRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    Optional<User> findByTrackingId(UUID trackingId);

    boolean existsByEmail(String email);

    List<User> findByRole(TypeRole role);

    List<User> findByActif(boolean actif);
}

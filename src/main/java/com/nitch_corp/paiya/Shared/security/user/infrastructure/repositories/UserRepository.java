package com.nitch_corp.paiya.Shared.security.user.infrastructure.repositories;

import com.nitch_corp.paiya.Shared.security.user.domain.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.modulith.NamedInterface;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@NamedInterface
public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u WHERE u.email = :email" )
    Optional<User> findByEmail( @Param("email") String email);

    @Query("SELECT u FROM User u WHERE u.trackingId = :trackingId")
    Optional<User> findByTrackingId(@Param("trackingId") UUID trackingId);

    @Query("SELECT u FROM User u WHERE u.actif = :isActive")
    List<User> findByIsActive(@Param("isActive") Boolean isActive);

    @Query("SELECT u FROM User u WHERE LOWER(u.firstName) LIKE LOWER(CONCAT('%', :firstName, '%'))")
    List<User> findByFirstNameContainingIgnoreCase(@Param("firstName") String firstName);

    @Query("SELECT u FROM User u WHERE LOWER(u.lastName) LIKE LOWER(CONCAT('%', :lastName, '%'))")
    List<User> findByLastNameContainingIgnoreCase(@Param("lastName") String lastName);

    @Query("SELECT u FROM User u WHERE LOWER(u.email) LIKE LOWER(CONCAT('%', :email, '%'))")
    List<User> findByEmailContainingIgnoreCase(@Param("email") String email);

    @Query(
            "SELECT u FROM User u WHERE LOWER(u.phone) LIKE LOWER(CONCAT('%', :phoneNumber, '%'))")
    List<User> findByPhoneNumberContainingIgnoreCase(@Param("phoneNumber") String phoneNumber);
}

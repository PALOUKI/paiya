package com.nitch_corp.paiya.events.infrastructure;

import com.nitch_corp.paiya.events.domain.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByTrackingId(UUID trackingId);
    Optional<Category> findByName(String name);
}

package com.nitch_corp.paiya.events.infrastructure;

import com.nitch_corp.paiya.events.domain.model.TicketTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TicketTemplateRepository extends JpaRepository<TicketTemplate, Long> {
    Optional<TicketTemplate> findByTrackingId(UUID trackingId);

    List<TicketTemplate> findAllByEventTrackingId(UUID eventTrackingId);

    void deleteByTrackingId(UUID trackingId);

  @Query("SELECT l FROM TicketTemplate l order by l.id desc" )
    List<TicketTemplate> getAll() ;
}

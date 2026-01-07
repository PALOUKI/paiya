package com.nitch_corp.paiya.Events.infrastructure;


import com.nitch_corp.paiya.Events.domain.model.Events;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface EventsRepository extends JpaRepository<Events, Integer> {
    Optional<Object> getEventsByTrackingId(UUID trackingId) ;


    @Query("SELECT e FROM Events e WHERE e.trackingId = :trackingId")
    Optional<Events> findByTrackingId(@Param("trackingId") UUID trackingId);

    @Query("select  e from Events e order by e.id desc ")
    List<Events> findAllEvents();

    @Query("SELECT e FROM Events e LEFT JOIN FETCH e.organizer ORDER BY e.id DESC")
    List<Events> findAllEventsWithOrganizer();

    @Query ("SELECT e FROM Events e order by e.id desc ")
    List<Events> getAllEvents();

    @Query("SELECT e FROM Events e WHERE e.organizer.trackingId = :organizerTrackingId ORDER BY e.startDateTime DESC")
    List<Events> findEventsByOrganizerTrackingId(@Param("organizerTrackingId") UUID organizerTrackingId);

    @Query("SELECT e FROM Events e WHERE e.organizer.id = :organizerId ORDER BY e.startDateTime DESC")
    List<Events> findEventsByOrganizerId(@Param("organizerId") Long organizerId);
}
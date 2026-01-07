package com.nitch_corp.paiya.Events.Application.mappers;

import com.nitch_corp.paiya.Events.Application.dtos.request.EventsRequest;
import com.nitch_corp.paiya.Events.Application.dtos.response.EventsResponse;
import com.nitch_corp.paiya.Events.domain.model.Events;
import com.nitch_corp.paiya.Shared.security.user.domain.models.User;
import com.nitch_corp.paiya.Shared.security.user.infrastructure.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class EventsMapper {

    private final UserRepository userRepository;

    public EventsResponse toResponse(Events event) {
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null");
        }

        // Gestion sécurisée de l'organizer (peut être null)
        UUID organizerId = null;
        String organizerName = "Organisateur inconnu";
        String organizerEmail = "email@inconnu.com";
        
        try {
            if (event.getOrganizer() != null) {
                organizerId = event.getOrganizer().getTrackingId();
                
                // Construction sécurisée du nom complet
                String firstName = event.getOrganizer().getFirstName();
                String lastName = event.getOrganizer().getLastName();
                
                if (firstName != null && lastName != null) {
                    organizerName = firstName + " " + lastName;
                } else if (firstName != null) {
                    organizerName = firstName;
                } else if (lastName != null) {
                    organizerName = lastName;
                } else {
                    organizerName = "Organisateur inconnu";
                }
                
                organizerEmail = event.getOrganizer().getEmail() != null ? 
                    event.getOrganizer().getEmail() : "email@inconnu.com";
            }
        } catch (Exception e) {
            // Gestion d'erreur robuste
            log.error("Erreur lors du chargement de l'organizer pour l'événement {}: {}", 
                event.getTrackingId(), e.getMessage());
        }

        return EventsResponse.builder()
                .trackingId(event.getTrackingId())
                .name(event.getName())
                .description(event.getDescription())
                .capacity(event.getCapacity())
                .localization(event.getLocalization())
                .startDateTime(event.getStartDateTime())
                .endDateTime(event.getEndDateTime())
                .images(event.getImages() != null ? new ArrayList<>(event.getImages()) : new ArrayList<>())
                .organizerId(organizerId)
                .organizerName(organizerName.trim())
                .organizerEmail(organizerEmail)
                .build();
    }

    public Events toEntity(EventsRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("EventsRequest cannot be null");
        }

        // Find the organizer user
        User organizer = userRepository.findByTrackingId(request.organizerId())
                .orElseThrow(() -> new IllegalArgumentException("Organizer not found with ID: " + request.organizerId()));

        Events event = new Events();
        event.setTrackingId(UUID.randomUUID());
        event.setName(request.name());
        event.setCapacity(request.capacity());
        event.setLocalization(request.localization());
        event.setDescription(request.description());
        event.setImages(request.images());
        event.setStartDateTime(request.startDateTime());
        event.setEndDateTime(request.endDateTime());
        event.setOrganizer(organizer);

        return event;
    }

    public Events toEntityFromResponse(EventsResponse response) {
        if (response == null) {
            throw new IllegalArgumentException("EventsResponse cannot be null");
        }

        // Find the organizer user
        User organizer = userRepository.findByTrackingId(response.organizerId())
                .orElseThrow(() -> new IllegalArgumentException("Organizer not found with ID: " + response.organizerId()));

        Events event = new Events();
        event.setTrackingId(response.trackingId());
        event.setName(response.name());
        event.setCapacity(response.capacity());
        event.setLocalization(response.localization());
        event.setDescription(response.description());
        event.setImages(response.images());
        event.setStartDateTime(response.startDateTime());
        event.setEndDateTime(response.endDateTime());
        event.setOrganizer(organizer);

        return event;
    }

    public List<EventsResponse> toResponseList(List<Events> events) {
        if (events == null) {
            throw new IllegalArgumentException("Events list cannot be null");
        }
        return events.stream()
                .map(this::toResponse)
                .toList();
    }
}

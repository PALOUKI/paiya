package com.nitch_corp.paiya.events.Application.mappers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.nitch_corp.paiya.events.Application.dtos.request.EventsRequest;
import com.nitch_corp.paiya.events.Application.dtos.response.EventsResponse;
import com.nitch_corp.paiya.events.domain.model.Category;
import com.nitch_corp.paiya.events.domain.model.Events;
import com.nitch_corp.paiya.events.infrastructure.CategoryRepository;
import com.nitch_corp.paiya.shared.securite.user.entities.User;
import com.nitch_corp.paiya.shared.securite.user.repositories.UserRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class EventsMapper {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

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

        UUID categoryId = null;
        String categoryName = null;
        try {
            if (event.getCategory() != null) {
                categoryId = event.getCategory().getTrackingId();
                categoryName = event.getCategory().getName();
            }
        } catch (Exception e) {
            log.error("Erreur lors du chargement de la categorie pour l'evenement {}: {}", 
                event.getTrackingId(), e.getMessage());
        }

        return EventsResponse.builder()
                .trackingId(event.getTrackingId())
                .name(event.getName())
                .description(event.getDescription())
                .capacity(event.getCapacity())
                .startDateTime(event.getStartDateTime())
                .endDateTime(event.getEndDateTime())
                .images(event.getImages() != null ? new ArrayList<>(event.getImages()) : new ArrayList<>())
                .organizerId(organizerId)
                .organizerName(organizerName.trim())
                .organizerEmail(organizerEmail)
                .categoryId(categoryId)
                .categoryName(categoryName)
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
        event.setDescription(request.description());
        event.setImages(request.images() != null ? new ArrayList<>(request.images()) : new ArrayList<>());
        event.setStartDateTime(request.startDateTime());
        event.setEndDateTime(request.endDateTime());
        event.setOrganizer(organizer);

        if (request.categoryId() != null) {
            Category category = categoryRepository.findByTrackingId(request.categoryId())
                    .orElse(null);
            event.setCategory(category);
        }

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
        event.setDescription(response.description());
        event.setImages(response.images() != null ? new ArrayList<>(response.images()) : new ArrayList<>());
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

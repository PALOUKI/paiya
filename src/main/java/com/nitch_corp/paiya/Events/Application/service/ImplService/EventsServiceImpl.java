package com.nitch_corp.paiya.Events.Application.service.ImplService;

import com.nitch_corp.paiya.Events.Application.dtos.request.EventsRequest;
import com.nitch_corp.paiya.Events.Application.dtos.response.EventsResponse;
import com.nitch_corp.paiya.Events.Application.mappers.EventsMapper;
import com.nitch_corp.paiya.Events.Application.service.EventsService;
import com.nitch_corp.paiya.Events.domain.exception.EventNotFoundException;
import com.nitch_corp.paiya.Events.domain.model.Events;
import com.nitch_corp.paiya.Events.infrastructure.EventsRepository;
import com.nitch_corp.paiya.Shared.storage.LocalFileStorageService;
import com.nitch_corp.paiya.Shared.security.user.domain.models.User;
import com.nitch_corp.paiya.Shared.security.user.infrastructure.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventsServiceImpl implements EventsService {

    private final EventsRepository eventsRepository;
    private final EventsMapper eventsMapper;
    private final LocalFileStorageService fileStorageService;
    private final UserRepository userRepository;

    public EventsRepository getEventsRepository() {
        return eventsRepository;
    }

    @Override
    public EventsResponse createEvent(EventsRequest request, List<MultipartFile> images) {
        log.info("Creating event: {}", request);

        Events event = eventsMapper.toEntity(request);
        Events savedEvent = eventsRepository.save(event);

        return eventsMapper.toResponse(savedEvent);
    }

    @Override
    @Transactional
    public List<EventsResponse> getAllEvents() {
        log.info("Fetching all events with proper organizer mapping");
        try {
            // Utiliser findAllEventsWithOrganizer() pour charger les organizers avec JOIN FETCH
            List<Events> events = eventsRepository.findAllEventsWithOrganizer();
            log.info("Found {} events in database", events.size());

            if (events.isEmpty()) {
                log.info("No events found, returning empty list");
                return new ArrayList<>();
            }

            // Utiliser le mapper EventsMapper pour un mapping correct avec organizerId
            return eventsMapper.toResponseList(events);
            
        } catch (Exception e) {
            log.error("Error in getAllEvents: {}", e.getMessage(), e);
            throw new RuntimeException("Erreur lors de la récupération des événements", e);
        }
    }

    @Override
    @Transactional
    public EventsResponse getEventByTrackingId(UUID trackingId) {
        log.info("Fetching event with trackingId: {}", trackingId);

        Events event = (Events) eventsRepository.getEventsByTrackingId(trackingId)
                .orElseThrow(() -> new EventNotFoundException("Event not found with trackingId: " + trackingId));

        return eventsMapper.toResponse(event);
    }

    @Override
    @Transactional
    public EventsResponse updateEvent(UUID trackingId, EventsRequest request) {
        log.info("Updating event {} with request: {}", trackingId, request);

        Events existingEvent = (Events) eventsRepository.getEventsByTrackingId(trackingId)
                .orElseThrow(() -> new EventNotFoundException("Event not found with trackingId: " + trackingId));

        existingEvent.setName(request.name());
        existingEvent.setDescription(request.description());
        existingEvent.setCapacity(request.capacity());
        existingEvent.setStartDateTime(request.startDateTime());
        existingEvent.setEndDateTime(request.endDateTime());
        existingEvent.setImages(request.images());

        Events updatedEvent = eventsRepository.save(existingEvent);

        return eventsMapper.toResponse(updatedEvent);
    }

    @Override
    @Transactional
    public void deleteEvent(UUID trackingId) {
        log.info("Deleting event with trackingId: {}", trackingId);

        Events event = (Events) eventsRepository.getEventsByTrackingId(trackingId)
                .orElseThrow(() -> new EventNotFoundException("Event not found with trackingId: " + trackingId));

        // Delete event images from MinIO service
        if (event.getImages() != null && !event.getImages().isEmpty()) {
            List<String> fileNames = fileStorageService.extractFileNamesFromUrls(event.getImages());
            for (String fileName : fileNames) {
                try {
                    fileStorageService.deleteFile(fileName, "image");
                    log.info("Deleted image file: {}", fileName);
                } catch (Exception e) {
                    log.warn("Failed to delete image file {}: {}", fileName, e.getMessage());
                }
            }
        }
        eventsRepository.delete(event);
    }




    @Override
    @Transactional
    public EventsResponse createEventWithPhotos(EventsRequest request, List<MultipartFile> images) {
        log.info("Creating event with photos: {}", request);

        EventsResponse event = createEvent(request, images);

        if (images != null && !images.isEmpty()) {
            Events savedEvent = (Events) eventsRepository.getEventsByTrackingId(event.trackingId())
                    .orElseThrow(() -> new EventNotFoundException("Event not found with trackingId: " + event.trackingId()));

            List<LocalFileStorageService.FileUploadResponse> uploadResponses = fileStorageService.uploadMultipleFiles(images, "image");

            List<String> photoUrls = uploadResponses.stream()
                    .map(LocalFileStorageService.FileUploadResponse::getFileUrl)
                    .collect(Collectors.toList());

            savedEvent.setImages(photoUrls);
            Events updatedEvent = eventsRepository.save(savedEvent);

            return eventsMapper.toResponse(updatedEvent);
        }

        return event;
    }

    @Override
    @Transactional
    public EventsResponse addImagesToEvent(UUID trackingId, List<MultipartFile> photos) {
        log.info("Adding photos to event {}", trackingId);

        Events event = (Events) eventsRepository.getEventsByTrackingId(trackingId)
                .orElseThrow(() -> new EventNotFoundException("Event not found with trackingId: " + trackingId));

        if (photos == null || photos.isEmpty()) {
            log.warn("No photos provided for event {}", trackingId);
            return eventsMapper.toResponse(event);
        }

        List<LocalFileStorageService.FileUploadResponse> uploadResponses = fileStorageService.uploadMultipleFiles(photos, "image");

        List<String> photoUrls = uploadResponses.stream()
                .map(LocalFileStorageService.FileUploadResponse::getFileUrl)
                .collect(Collectors.toList());

        log.info("Photo URLs from local storage: {}", photoUrls);

        List<String> existingPhotos = event.getImages() != null ? event.getImages() : new ArrayList<>();
        log.info("Existing photos before adding: {}", existingPhotos);
        
        existingPhotos.addAll(photoUrls);
        log.info("All photos after adding new ones: {}", existingPhotos);

        event.setImages(existingPhotos);
        log.info("Event images set to: {}", event.getImages());
        
        Events updatedEvent = eventsRepository.save(event);
        log.info("Updated event images after save: {}", updatedEvent.getImages());

        return eventsMapper.toResponse(updatedEvent);
    }

    @Override
    @Transactional
    public EventsResponse removeImagesFromEvent(UUID trackingId, List<Long> imageIds) {
        log.info("Removing photos {} from event {}", imageIds, trackingId);

        Events event = (Events) eventsRepository.getEventsByTrackingId(trackingId)
                .orElseThrow(() -> new EventNotFoundException("Event not found with trackingId: " + trackingId));

        // Delete specific images from local storage
        if (event.getImages() != null && !event.getImages().isEmpty() && imageIds != null && !imageIds.isEmpty()) {
            List<String> imageUrls = new ArrayList<>(event.getImages());
            List<String> urlsToRemove = new ArrayList<>();
            
            // Remove images by index (assuming imageIds are indices)
            for (Long imageId : imageIds) {
                int index = imageId.intValue();
                if (index >= 0 && index < imageUrls.size()) {
                    String urlToRemove = imageUrls.get(index);
                    urlsToRemove.add(urlToRemove);
                    
                    // Extract filename and delete from local storage
                    String fileName = fileStorageService.extractFileNameFromUrl(urlToRemove);
                    if (fileName != null) {
                        try {
                            fileStorageService.deleteFile(fileName, "image");
                            log.info("Deleted image file: {}", fileName);
                        } catch (Exception e) {
                            log.warn("Failed to delete image file {}: {}", fileName, e.getMessage());
                        }
                    }
                }
            }
            
            // Remove URLs from event
            imageUrls.removeAll(urlsToRemove);
            event.setImages(imageUrls);
            eventsRepository.save(event);
        }
        return eventsMapper.toResponse(event);
    }

    @Override
    @Transactional
    public List<EventsResponse> getEventsByOrganizer(UUID organizerTrackingId) {
        log.info("Fetching events for organizer with trackingId: {}", organizerTrackingId);
        
        // Vérifier que l'organisateur existe
        User organizer = userRepository.findByTrackingId(organizerTrackingId)
                .orElseThrow(() -> new IllegalArgumentException("Organisateur non trouvé avec trackingId: " + organizerTrackingId));
        
        // Récupérer les événements de cet organisateur
        List<Events> events = eventsRepository.findEventsByOrganizerTrackingId(organizerTrackingId);
        
        log.info("Found {} events for organizer: {}", events.size(), organizerTrackingId);
        
        return events.stream()
                .map(eventsMapper::toResponse)
                .collect(Collectors.toList());
    }
}

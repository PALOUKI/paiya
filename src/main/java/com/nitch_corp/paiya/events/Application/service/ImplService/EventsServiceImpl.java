package com.nitch_corp.paiya.events.Application.service.ImplService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.nitch_corp.paiya.events.Application.dtos.request.EventsRequest;
import com.nitch_corp.paiya.events.Application.dtos.response.EventsResponse;
import com.nitch_corp.paiya.events.Application.mappers.EventsMapper;
import com.nitch_corp.paiya.events.Application.service.EventsService;
import com.nitch_corp.paiya.events.domain.exception.EventNotFoundException;
import com.nitch_corp.paiya.events.domain.model.Category;
import com.nitch_corp.paiya.events.domain.model.Events;
import com.nitch_corp.paiya.events.infrastructure.CategoryRepository;
import com.nitch_corp.paiya.events.infrastructure.EventsRepository;
import com.nitch_corp.paiya.shared.external.storage.LocalFileService;
import com.nitch_corp.paiya.shared.securite.user.entities.User;
import com.nitch_corp.paiya.shared.securite.user.repositories.UserRepository;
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
    private final LocalFileService localFileService;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public EventsRepository getEventsRepository() {
        return eventsRepository;
    }

    @Override
    @Transactional
    public EventsResponse createEvent(EventsRequest request, List<MultipartFile> images) {
        log.info("Creating event: {}", request);

        Events event = eventsMapper.toEntity(request);
        if (event.getImages() == null) {
            event.setImages(new ArrayList<>());
        }
        Events savedEvent = eventsRepository.save(event);

        return eventsMapper.toResponse(savedEvent);
    }

    @Override
    @Transactional
    public List<EventsResponse> getAllEvents() {
        log.info("Fetching all events with proper organizer mapping");
        try {
            List<Events> events = eventsRepository.findAllEventsWithOrganizer();
            log.info("Found {} events in database", events.size());

            if (events.isEmpty()) {
                log.info("No events found, returning empty list");
                return new ArrayList<>();
            }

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
    public EventsResponse updateEventWithPhotos(UUID trackingId, EventsRequest request, List<String> keptImages, List<MultipartFile> photos) {
        log.info("Updating event {} with photos", trackingId);

        Events existingEvent = (Events) eventsRepository.getEventsByTrackingId(trackingId)
                .orElseThrow(() -> new EventNotFoundException("Event not found with trackingId: " + trackingId));

        existingEvent.setName(request.name());
        existingEvent.setDescription(request.description());
        existingEvent.setCapacity(request.capacity());
        existingEvent.setStartDateTime(request.startDateTime());
        existingEvent.setEndDateTime(request.endDateTime());

        if (request.categoryId() != null) {
            Category category = categoryRepository.findByTrackingId(request.categoryId()).orElse(null);
            existingEvent.setCategory(category);
        } else {
            existingEvent.setCategory(null);
        }

        // Start with kept images (existing images the frontend wants to keep)
        List<String> finalImages = keptImages != null ? new ArrayList<>(keptImages) : new ArrayList<>();

        // Upload new photos and add their URLs
        if (photos != null && !photos.isEmpty()) {
            log.info("Uploading {} new photos for event {}", photos.size(), trackingId);
            List<LocalFileService.FileUploadResponse> uploadResponses = localFileService.uploadMultipleFiles(photos, "images");
            List<String> newUrls = uploadResponses.stream()
                    .map(LocalFileService.FileUploadResponse::getFileUrl)
                    .collect(Collectors.toList());
            log.info("New photo URLs: {}", newUrls);
            finalImages.addAll(newUrls);
        }

        log.info("Final images list ({} items): {}", finalImages.size(), finalImages);
        existingEvent.setImages(finalImages);
        Events updatedEvent = eventsRepository.save(existingEvent);
        return eventsMapper.toResponse(updatedEvent);
    }

    @Override
    @Transactional
    public void deleteEvent(UUID trackingId) {
        log.info("Deleting event with trackingId: {}", trackingId);

        Events event = (Events) eventsRepository.getEventsByTrackingId(trackingId)
                .orElseThrow(() -> new EventNotFoundException("Event not found with trackingId: " + trackingId));

        if (event.getImages() != null && !event.getImages().isEmpty()) {
            List<String> fileNames = localFileService.extractFileNamesFromUrls(event.getImages());
            for (String fileName : fileNames) {
                try {
                    localFileService.deleteFile(fileName, "images");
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

        // Upload images first to get URLs
        List<String> imageUrls = new ArrayList<>();
        if (images != null && !images.isEmpty()) {
            log.info("Uploading {} images", images.size());
            List<LocalFileService.FileUploadResponse> uploadResponses = localFileService.uploadMultipleFiles(images, "images");
            imageUrls = uploadResponses.stream()
                    .map(LocalFileService.FileUploadResponse::getFileUrl)
                    .collect(Collectors.toList());
            log.info("Uploaded image URLs: {}", imageUrls);
        }

        // Create the entity directly (avoid double-save)
        User organizer = userRepository.findByTrackingId(request.organizerId())
                .orElseThrow(() -> new IllegalArgumentException("Organizer not found with ID: " + request.organizerId()));

        Events event = new Events();
        event.setTrackingId(UUID.randomUUID());
        event.setName(request.name());
        event.setDescription(request.description());
        event.setCapacity(request.capacity());
        event.setStartDateTime(request.startDateTime());
        event.setEndDateTime(request.endDateTime());
        event.setImages(imageUrls);
        event.setOrganizer(organizer);

        if (request.categoryId() != null) {
            Category category = categoryRepository.findByTrackingId(request.categoryId()).orElse(null);
            event.setCategory(category);
        }

        Events savedEvent = eventsRepository.save(event);
        log.info("Event created with {} images", savedEvent.getImages().size());
        return eventsMapper.toResponse(savedEvent);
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

        List<LocalFileService.FileUploadResponse> uploadResponses = localFileService.uploadMultipleFiles(photos, "images");

        List<String> photoUrls = uploadResponses.stream()
                .map(LocalFileService.FileUploadResponse::getFileUrl)
                .collect(Collectors.toList());

        log.info("Photo URLs: {}", photoUrls);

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

        if (event.getImages() != null && !event.getImages().isEmpty() && imageIds != null && !imageIds.isEmpty()) {
            List<String> imageUrls = new ArrayList<>(event.getImages());
            List<String> urlsToRemove = new ArrayList<>();
            
            for (Long imageId : imageIds) {
                int index = imageId.intValue();
                if (index >= 0 && index < imageUrls.size()) {
                    String urlToRemove = imageUrls.get(index);
                    urlsToRemove.add(urlToRemove);
                    
                    String fileName = localFileService.extractFileNameFromUrl(urlToRemove);
                    if (fileName != null) {
                        try {
                            localFileService.deleteFile(fileName, "images");
                            log.info("Deleted image file: {}", fileName);
                        } catch (Exception e) {
                            log.warn("Failed to delete image file {}: {}", fileName, e.getMessage());
                        }
                    }
                }
            }
            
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
        
        User organizer = userRepository.findByTrackingId(organizerTrackingId)
                .orElseThrow(() -> new IllegalArgumentException("Organisateur non trouvé avec trackingId: " + organizerTrackingId));
        
        List<Events> events = eventsRepository.findEventsByOrganizerTrackingId(organizerTrackingId);
        
        log.info("Found {} events for organizer: {}", events.size(), organizerTrackingId);
        
        return events.stream()
                .map(eventsMapper::toResponse)
                .collect(Collectors.toList());
    }
}

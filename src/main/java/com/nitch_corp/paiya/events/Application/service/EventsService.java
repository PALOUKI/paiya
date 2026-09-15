package com.nitch_corp.paiya.events.Application.service;

import com.nitch_corp.paiya.events.Application.dtos.request.EventsRequest;
import com.nitch_corp.paiya.events.Application.dtos.response.EventsResponse;
import com.nitch_corp.paiya.events.infrastructure.EventsRepository;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;


public interface EventsService {

    EventsResponse createEvent(EventsRequest request, List<MultipartFile> images);

    EventsResponse createEventWithPhotos(EventsRequest request, List<MultipartFile> photos);

    List<EventsResponse> getAllEvents();

    EventsResponse getEventByTrackingId(UUID trackingId);

    EventsResponse updateEvent(UUID trackingId, EventsRequest request);

    EventsResponse updateEventWithPhotos(UUID trackingId, EventsRequest request, List<String> keptImages, List<MultipartFile> photos);

    void deleteEvent(UUID trackingId);


    EventsResponse addImagesToEvent(UUID trackingId, List<MultipartFile> photos);

    EventsResponse removeImagesFromEvent(UUID trackingId, List<Long> imageIds);

    List<EventsResponse> getEventsByOrganizer(UUID organizerTrackingId);

    // Méthode pour diagnostic - accès direct au repository
    EventsRepository getEventsRepository();
}
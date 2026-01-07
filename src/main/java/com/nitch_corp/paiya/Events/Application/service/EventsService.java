package com.nitch_corp.paiya.Events.Application.service;


import com.nitch_corp.paiya.Events.Application.dtos.request.EventsRequest;
import com.nitch_corp.paiya.Events.Application.dtos.response.EventsResponse;
import com.nitch_corp.paiya.Events.infrastructure.EventsRepository;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;


public interface EventsService {

    EventsResponse createEvent(EventsRequest request, List<MultipartFile> images);

    EventsResponse createEventWithPhotos(EventsRequest request, List<MultipartFile> photos);

    List<EventsResponse> getAllEvents();

    EventsResponse getEventByTrackingId(UUID trackingId);

    EventsResponse updateEvent(UUID trackingId, EventsRequest request);

    void deleteEvent(UUID trackingId);


    EventsResponse addImagesToEvent(UUID trackingId, List<MultipartFile> photos);

    EventsResponse removeImagesFromEvent(UUID trackingId, List<Long> imageIds);

    List<EventsResponse> getEventsByOrganizer(UUID organizerTrackingId);

    // Méthode pour diagnostic - accès direct au repository
    EventsRepository getEventsRepository();
}
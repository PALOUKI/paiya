package com.nitch_corp.paiya.Events.Application.service;

import com.nitch_corp.paiya.Events.Application.dtos.request.TicketTemplateRequest;
import com.nitch_corp.paiya.Events.Application.dtos.response.TicketTemplateResponse;

import java.util.List;
import java.util.UUID;

public interface TicketTemplateService {


    void delete(UUID trackingIdTicketTemplate) ;

    TicketTemplateResponse get(UUID trackingIdTicketTemplate) ;

    List<TicketTemplateResponse> getAll() ;

    TicketTemplateResponse create(TicketTemplateRequest request);

    TicketTemplateResponse update(TicketTemplateRequest request , UUID trackingIdTicket) ;


    List<TicketTemplateResponse> getAllForOneEvent(UUID trackingIdEvent) ;



}

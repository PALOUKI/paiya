package com.nitch_corp.paiya.Events.Application.service;

import com.nitch_corp.paiya.Events.Application.dtos.request.OptionRequest;
import com.nitch_corp.paiya.Events.Application.dtos.response.OptionResponse;

import java.util.List;
import java.util.UUID;



public interface OptionsService {

    OptionResponse create(OptionRequest request) ;

    List<OptionResponse> getAll() ;  

    void delete(UUID trackingIdOption) ;

    OptionResponse create(OptionRequest  request, UUID trackingIdOption) ;


    OptionResponse get(UUID trackingIdOptoin );

}

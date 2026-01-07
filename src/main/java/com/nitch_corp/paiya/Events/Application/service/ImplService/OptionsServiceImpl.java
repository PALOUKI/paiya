package com.nitch_corp.paiya.Events.Application.service.ImplService;

import java.util.List;
import java.util.UUID;

import com.nitch_corp.paiya.Events.Application.dtos.request.OptionRequest;
import com.nitch_corp.paiya.Events.Application.dtos.response.OptionResponse;
import com.nitch_corp.paiya.Events.Application.mappers.OptionsMapper;
import com.nitch_corp.paiya.Events.Application.service.OptionsService;
import com.nitch_corp.paiya.Events.domain.model.Options;
import com.nitch_corp.paiya.Events.infrastructure.OptionsRepository;

import org.springframework.stereotype.Service;
import io.jsonwebtoken.lang.Assert;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
public class OptionsServiceImpl  implements OptionsService {

    private final OptionsMapper mapper ;

    private final OptionsRepository repository ;


    public OptionsServiceImpl(
            OptionsMapper mapper,
            OptionsRepository repository
    ){
        this.mapper = mapper ;
        this.repository = repository;
    }

    

    @Override
    @Transactional
    public OptionResponse create(OptionRequest request) {

        Assert.notNull(request, "make sure that request is not null");

        Options option = this.mapper.toEntity(request);

        option.setTrackingId(UUID.randomUUID());
        this.repository.save(option);

        return  this.mapper.toResponse(option);
    }

    @Override
    @Transactional
    public List<OptionResponse> getAll() {
        return  this.repository.getAll()
                .stream().map(this.mapper::toResponse)
                .toList() ;
    }

    @Override
    @Transactional
    public void delete(UUID trackingIdOption) {
       Assert.notNull(trackingIdOption  , "make that  option tracking id is not null");

       Options result = this.repository.getByTrackingId(trackingIdOption)
               .orElseThrow(()-> new IllegalArgumentException("option not found or tracking id invalid"));

       this.repository.delete(result);
    }

    @Override
    @Transactional
    public OptionResponse create(OptionRequest request, UUID trackingIdOption) {
        Assert.notNull(trackingIdOption , "make sure that option");
        Assert.notNull(request , "make sure that request is not null");

        Options option = this.mapper.toEntity(request) ;

        option.setTrackingId(UUID.randomUUID());

        option = this.repository.save(option) ;

        return this.mapper.toResponse(option) ;


    }

    @Override
    @Transactional
    public OptionResponse get(UUID trackingIdOption) {
      Assert.notNull(trackingIdOption , "make sure that ");

      var option = this.repository.getByTrackingId(trackingIdOption)
              .orElseThrow(()-> new RuntimeException("option not found or tracking id invalid"));

      return this.mapper.toResponse(option);
    }

}
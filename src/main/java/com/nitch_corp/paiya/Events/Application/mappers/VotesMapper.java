package com.nitch_corp.paiya.Events.Application.mappers;


import com.nitch_corp.paiya.Events.Application.dtos.request.VotesRequest;
import com.nitch_corp.paiya.Events.Application.dtos.response.OptionsResponse;
import com.nitch_corp.paiya.Events.Application.dtos.response.VotesResponse;
import com.nitch_corp.paiya.Events.domain.model.Events;
import com.nitch_corp.paiya.Events.domain.model.Options;
import com.nitch_corp.paiya.Events.domain.model.Votes;
import com.nitch_corp.paiya.Shared.security.user.domain.models.User;
import io.jsonwebtoken.lang.Assert;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class VotesMapper {


    public VotesResponse toResponse(Votes entity, List<Options> options){

        Assert.notNull(entity , "entity null  to  votes mapper");
        Assert.notNull(entity.getEvent() , "make sure that the event is not null");

        // Convertir les entités Options en DTOs OptionsResponse
        List<OptionsResponse> optionsResponse = options.stream()
                .map(option -> OptionsResponse.builder()
                        .trackingId(option.getTrackingId())
                        .name(option.getName())
                        .build())
                .toList();

        return VotesResponse.builder()
                .trackingId(entity.getTrackingId())
                .eventTrackingId(entity.getEvent().getTrackingId())
                .creatorId(entity.getCreator() != null ? entity.getCreator().getTrackingId() : null)
                .options(optionsResponse)
                .question(entity.getQuestion())
                .statusVote(entity.isStatusVote())
                .build() ;
    }

    public Votes toEntity(VotesRequest request, Events events, User creator){
        Assert.notNull( request , "request null  to  votes mapper");
        Assert.notNull(events , "make sure that the event is not null");
        Assert.notNull(creator , "make sure that the creator is not null");

        return Votes.builder()
                .question(request.question())
                .event(events)
                .creator(creator)
                .trackingId(UUID.randomUUID())
                .statusVote(true)
                .build();
    }

    public List<Options> createOptionsForVote(VotesRequest request, Votes vote) {
        return request.options()
                .stream().map(option->
                        Options.builder()
                                .name(option.name())
                                .trackingId(UUID.randomUUID())
                                .votes(vote)
                                .build()
                ).toList();
    }

    // Méthode de compatibilité pour les anciens appels sans User
    public Votes toEntity(VotesRequest request, Events events){
        Assert.notNull( request , "request null  to  votes mapper");
        Assert.notNull(events , "make sure that the event is not null");

        return Votes.builder()
                .question(request.question())
                .event(events)
                .trackingId(UUID.randomUUID())
                .statusVote(true)
                .build();
    }



}

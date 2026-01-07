package com.nitch_corp.paiya.Events.Application.service.ImplService;


import com.nitch_corp.paiya.Events.Application.dtos.request.VotesRequest;
import com.nitch_corp.paiya.Events.Application.dtos.response.VotesResponse;
import com.nitch_corp.paiya.Events.Application.mappers.VotesMapper;
import com.nitch_corp.paiya.Events.Application.service.VotesService;
import com.nitch_corp.paiya.Events.domain.model.Events;
import com.nitch_corp.paiya.Events.domain.model.Options;
import com.nitch_corp.paiya.Events.domain.model.Votes;
import com.nitch_corp.paiya.Events.infrastructure.EventsRepository;
import com.nitch_corp.paiya.Events.infrastructure.OptionsRepository;
import com.nitch_corp.paiya.Events.infrastructure.VotesRepository;
import com.nitch_corp.paiya.Shared.security.user.domain.models.User;
import com.nitch_corp.paiya.Shared.security.user.infrastructure.repositories.UserRepository;
import io.jsonwebtoken.lang.Assert;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class VotesServiceImpl implements VotesService {

    private final VotesRepository repository ;
    private final EventsRepository eventsRepository ;
    private final UserRepository userRepository;
    private final OptionsRepository optionsRepository;
    private  final VotesMapper mapper ;

    public VotesServiceImpl(VotesRepository repository, EventsRepository eventsRepository, UserRepository userRepository, OptionsRepository optionsRepository, VotesMapper mapper) {
        this.repository = repository;
        this.eventsRepository = eventsRepository;
        this.userRepository = userRepository;
        this.optionsRepository = optionsRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public VotesResponse create(VotesRequest request) {

        Assert.notNull(request  , "make sure that  request is not null");
        Assert.notNull(request.eventId() , "make sure that  eventId is not null");
        Assert.notNull(request.creatorId() , "make sure that  creatorId is not null");

        Events events = this.eventsRepository.findByTrackingId(request.eventId())
                .orElseThrow(()-> new IllegalArgumentException("this events do not exist"));

        User creator = this.userRepository.findByTrackingId(request.creatorId())
                .orElseThrow(() -> new IllegalArgumentException("Creator user not found"));

        Votes vote = this.mapper.toEntity(request , events, creator);
        vote = this.repository.save(vote);

        // Créer et sauvegarder les options séparément
        List<Options> options = this.mapper.createOptionsForVote(request, vote);
        options = this.optionsRepository.saveAll(options);

        return this.mapper.toResponse(vote, options);
    }

    @Override
   @Transactional
    public VotesResponse update(VotesRequest request, UUID trackingIdVote) {

        Assert.notNull(trackingIdVote , "make sure that  vote tracking_id is not null");

        Assert.notNull(request , "make sure that request is not null");


        Votes votes = this.repository.getVotesByTrackingId(trackingIdVote)
                .orElseThrow(()-> new RuntimeException("vote not found or invalid tracking_id")) ;


        Events events = this.eventsRepository.findByTrackingId(request.eventId())
                .orElseThrow(()-> new IllegalArgumentException("this events do not exist"));

        // Supprimer les anciennes options
        List<Options> oldOptions = this.optionsRepository.findByVoteTrackingId(trackingIdVote);
        this.optionsRepository.deleteAll(oldOptions);

        // Mettre à jour le vote
        votes.setQuestion(request.question());
        Votes voteUpdated = this.repository.save(votes);

        // Créer les nouvelles options
        List<Options> newOptions = this.mapper.createOptionsForVote(request, voteUpdated);
        newOptions = this.optionsRepository.saveAll(newOptions);

        return this.mapper.toResponse(voteUpdated, newOptions);






    }

    @Override
    @Transactional
    public void delete(UUID trackingIdVotes) {

        Assert.notNull(trackingIdVotes , "make sure that  vote tracking not null");

        var vote =  this.repository.getVotesByTrackingId(trackingIdVotes)
                .orElseThrow(()-> new RuntimeException("vote not found or alrealdy deleted"));

        // Supprimer d'abord les options associées
        List<Options> options = this.optionsRepository.findByVoteTrackingId(trackingIdVotes);
        this.optionsRepository.deleteAll(options);

        this.repository.delete(vote);
    }

    @Override
    @Transactional
    public List<VotesResponse> listVotes() {
        return Optional.ofNullable( this.repository.getAllVotes())
                .orElse(Collections.emptyList())
                .stream().map(vote -> {
                    List<Options> options = this.optionsRepository.findByVoteTrackingId(vote.getTrackingId());
                    return this.mapper.toResponse(vote, options);
                })
                .toList();
    }

    @Override
    @Transactional
    public List<VotesResponse> listForOneEvent(UUID trackingIdEvent) {

        Assert.notNull(trackingIdEvent , "make sure that  event tracking id is not null");

        Events events = this.eventsRepository.findByTrackingId(trackingIdEvent)
                .orElseThrow(()-> new RuntimeException("event not found or tracking id invalid"));


        return  Optional.ofNullable(this.repository.getAllVotesByTrackingIdEvent(events.getId()))
                .orElse(Collections.emptyList())
                .stream()
                .map(vote -> {
                    List<Options> options = this.optionsRepository.findByVoteTrackingId(vote.getTrackingId());
                    return this.mapper.toResponse(vote, options);
                })
                .toList() ;
    }

    @Override
    @Transactional
    public VotesResponse getByTrackingId(UUID trackingIdVote) {
        Assert.notNull(trackingIdVote  , "make sure that vote tracking id is not null");

        var result =  this.repository.getVotesByTrackingId(trackingIdVote)
                .orElse(null) ;

        if (result == null) {
            return null;
        }

        List<Options> options = this.optionsRepository.findByVoteTrackingId(trackingIdVote);
        return this.mapper.toResponse(result, options);
    }
}

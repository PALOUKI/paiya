package com.nitch_corp.paiya.Events.Application.dtos.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.util.List;
import java.util.UUID;

@Builder
public record VotesResponse(
        @JsonProperty("trackingId")
        UUID trackingId,

        @JsonProperty("question")
        String question,

        @JsonProperty("options")
        List<OptionsResponse> options,

        @JsonProperty("statusVote")
        boolean statusVote,

        @JsonProperty("eventTrackingId")
        UUID eventTrackingId,

        @JsonProperty("creatorId")
        UUID creatorId
) {}
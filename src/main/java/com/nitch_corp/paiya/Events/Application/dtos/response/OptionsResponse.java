package com.nitch_corp.paiya.Events.Application.dtos.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.util.UUID;

@Builder
public record OptionsResponse(
        @JsonProperty("trackingId")
        UUID trackingId,

        @JsonProperty("name")
        String name
) {}

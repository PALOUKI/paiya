package com.nitch_corp.paiya.Events.domain.exception;

import org.springframework.modulith.NamedInterface;

@NamedInterface
public class EventNotFoundException extends RuntimeException {
    public EventNotFoundException(String message) {
        super(message);
    }
}

package com.nitch_corp.paiya.Events.domain.enums;

import org.springframework.modulith.NamedInterface;

@NamedInterface
public enum TicketStatus {
    ACTIVE,
    USED,
    CANCELLED,
    EXPIRED
}
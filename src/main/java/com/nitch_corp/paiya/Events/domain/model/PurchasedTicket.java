package com.nitch_corp.paiya.Events.domain.model;

import com.nitch_corp.paiya.Events.domain.enums.TicketStatus;
import com.nitch_corp.paiya.Shared.security.user.domain.models.User;
import com.nitch_corp.paiya.Shared.utils.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.modulith.NamedInterface;

import java.util.UUID;

@NamedInterface
@Entity
@Table(name = "PURCHASED_TICKETS")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PurchasedTicket extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true,updatable = false)
    private UUID ticketTrackingId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buyer_id", nullable = false)
    private User buyer;

    private int numberOfTicketsBought;

    @Column(length = 500)
    private String qrCodeUrl;

    @Column(unique = true, length = 50)
    private String voucherCode;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private TicketStatus status = TicketStatus.ACTIVE;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_template_id", nullable = false)
    private TicketTemplate ticketTemplate;
}
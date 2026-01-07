package com.nitch_corp.paiya.Events.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.nitch_corp.paiya.Shared.utils.BaseEntity;
import jakarta.persistence.*;
import lombok.*;


import java.util.UUID;

@Entity
@Table(name = "OPTIONS")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Options extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, unique = true,updatable = false)
    private UUID trackingId;

    @Column(name = "name", nullable = false,length = 50)
    private String name;

    @ManyToOne
    @JoinColumn(name = "votes_id")
    private Votes votes;

}

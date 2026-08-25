package com.nitch_corp.paiya.events.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import com.nitch_corp.paiya.events.domain.model.Votes;
import com.nitch_corp.paiya.shared.utils.BaseEntity;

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

package com.nitch_corp.paiya.events.domain.model;

import jakarta.persistence.*;
import lombok.*;
import com.nitch_corp.paiya.shared.utils.BaseEntity;

import java.util.UUID;

@Builder
@Entity
@Table(name = "CATEGORIES")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Category extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, updatable = false)
    private UUID trackingId;

    @Column(nullable = false, length = 100)
    private String name;
}

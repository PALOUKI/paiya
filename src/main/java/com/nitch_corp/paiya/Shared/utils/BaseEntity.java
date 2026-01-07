package com.nitch_corp.paiya.Shared.utils;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.modulith.NamedInterface;

import java.io.Serializable;
import java.time.LocalDateTime;

@NamedInterface
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public abstract class BaseEntity implements Serializable {

    @Column(updatable = false, length = 36)
    @CreatedBy
    private String createdBy;

    @Column(length = 36)
    @LastModifiedBy
    private String updatedBy;

    @Column(updatable = false, length = 36)
    @CreatedDate
    @CreationTimestamp
    private LocalDateTime dateCreated;

    @Column(length = 36)
    @LastModifiedDate
    @UpdateTimestamp
    private LocalDateTime updatedAt;

}

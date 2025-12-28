package com.example.do_consultation.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "pakar_specialist")
@EntityListeners(AuditingEntityListener.class)
@Data
public class PakarSpecialist {

    @EmbeddedId
    private PakarSpecialistId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("pakarProfileId")
    @JoinColumn(name = "pakar_profile_id", nullable = false)
    private PakarProfile pakarProfile;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("specialistId")
    @JoinColumn(name = "specialist_id", nullable = false)
    private Specialist specialist;

    private Integer yearExp;
    private String description;

    @CreatedDate
    private LocalDateTime createdDate;

    @LastModifiedDate
    private LocalDateTime modifiedDate;

    @CreatedBy
    @Column(name = "created_by", nullable = false)
    private String createdBy;

    @LastModifiedBy
    @Column(name = "modified_by", nullable = false)
    private String modifiedBy;
}

package com.example.do_consultation.entity;

import jakarta.persistence.Embeddable;
import lombok.Data;

import java.io.Serializable;

@Data
@Embeddable
public class PakarSpecialistId implements Serializable {

    private Long pakarProfileId;
    private Long specialistId;
}

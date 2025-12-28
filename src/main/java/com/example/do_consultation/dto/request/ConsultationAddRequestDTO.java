package com.example.do_consultation.dto.request;

import com.example.do_consultation.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ConsultationAddRequestDTO {
    private Long pakarProfileId;

    private LocalDateTime startTime;
    private LocalDateTime endTime;
}

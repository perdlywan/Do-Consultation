package com.example.do_consultation.dto.request;

import com.example.do_consultation.enums.Role;
import com.example.do_consultation.enums.Status;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserAddConsultationScheduleRequestDTO {
    private Long pakarProfileId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}

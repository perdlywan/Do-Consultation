package com.example.do_consultation.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ConsultationScheduleResponse {

    private Long id;
    private Long userId;
    private Long pakarProfileId;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private String link;
    private String status;
}

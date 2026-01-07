package com.example.do_consultation.dto.request;

import com.example.do_consultation.enums.Status;
import lombok.Data;

@Data
public class AdminUpdateConsultationScheduleRequestDTO {
    private Status status;
    private String link;
}

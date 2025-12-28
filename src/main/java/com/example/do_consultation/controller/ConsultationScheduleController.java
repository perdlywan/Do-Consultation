package com.example.do_consultation.controller;

import com.example.do_consultation.dto.request.ConsultationAddRequestDTO;
import com.example.do_consultation.service.ConsultationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/consultations")
public class ConsultationScheduleController {
    private final ConsultationService consultationService;

    @PostMapping
    public void addConsultation(@RequestBody ConsultationAddRequestDTO request){
        consultationService.addConsultation(request);
    }
}

package com.example.do_consultation.service;

import com.example.do_consultation.dto.request.ConsultationAddRequestDTO;
import com.example.do_consultation.dto.response.ConsultationScheduleResponse;
import com.example.do_consultation.entity.ConsultationSchedule;
import com.example.do_consultation.entity.PakarProfile;
import com.example.do_consultation.entity.User;
import com.example.do_consultation.enums.ConsultationStatus;
import com.example.do_consultation.repository.ConsultationScheduleRepository;
import com.example.do_consultation.repository.PakarProfileRepository;
import com.example.do_consultation.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConsultationService {

    private final ConsultationScheduleRepository consultationScheduleRepository;
    private final UserRepository userRepository;
    private final PakarProfileRepository pakarProfileRepository;

    @Transactional
    public void addConsultation(ConsultationAddRequestDTO request) {

        User user = (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        PakarProfile pakarProfile = pakarProfileRepository
                .findById(request.getPakarProfileId())
                .orElseThrow(() -> new RuntimeException("Pakar profile not found"));

        if (request.getEndTime().isBefore(request.getStartTime())) {
            throw new RuntimeException("Invalid consultation time");
        }

        ConsultationSchedule consultation = new ConsultationSchedule();
        consultation.setUser(user);
        consultation.setPakarProfile(pakarProfile);
        consultation.setStartTime(request.getStartTime());
        consultation.setEndTime(request.getEndTime());
        consultation.setStatus(ConsultationStatus.PENDING);

        consultationScheduleRepository.save(consultation);
    }
}



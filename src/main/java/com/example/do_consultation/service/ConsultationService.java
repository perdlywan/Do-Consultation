package com.example.do_consultation.service;

import com.example.do_consultation.dto.request.AdminUpdateConsultationScheduleRequestDTO;
import com.example.do_consultation.dto.request.UserAddConsultationScheduleRequestDTO;
import com.example.do_consultation.entity.ConsultationSchedule;
import com.example.do_consultation.entity.PakarProfile;
import com.example.do_consultation.entity.User;
import com.example.do_consultation.enums.Status;
import com.example.do_consultation.repository.ConsultationScheduleRepository;
import com.example.do_consultation.repository.PakarProfileRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ConsultationService {
    private final ConsultationScheduleRepository consultationScheduleRepository;
    private final PakarProfileRepository pakarProfileRepository;

    public void addConsultation(UserAddConsultationScheduleRequestDTO request){
        PakarProfile pakar = pakarProfileRepository.findById(request.getPakarProfileId())
                .orElseThrow(() -> new RuntimeException("Pakar tidak ditemukan!"));

        if (request.getEndTime().isBefore(request.getStartTime())) {
            throw new RuntimeException("End time harus setelah start time");
        }

        if (request.getStartTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Waktu konsultasi tidak boleh di masa lalu");
        }

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated() || auth.getPrincipal() instanceof String) {
            throw new RuntimeException("Unauthorized");
        }

        User user = (User) auth.getPrincipal();

        ConsultationSchedule schedule = new ConsultationSchedule();
        schedule.setUserId(user.getId());
        schedule.setPakarProfileId(request.getPakarProfileId());
        schedule.setStartTime(request.getStartTime());
        schedule.setEndTime(request.getEndTime());
        schedule.setStatus(Status.PENDING);
        consultationScheduleRepository.save(schedule);
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void UpdateConsultationSchedule (AdminUpdateConsultationScheduleRequestDTO request, Long id) {
        ConsultationSchedule schedule = consultationScheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jadwal konsultasi tidak ditemukan!"));

        schedule.setLink(request.getLink());
        schedule.setStatus(request.getStatus());
        consultationScheduleRepository.save(schedule);
    }
}

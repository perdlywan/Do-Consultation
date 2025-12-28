package com.example.do_consultation.repository;

import com.example.do_consultation.entity.ConsultationSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ConsultationScheduleRepository extends JpaRepository<ConsultationSchedule, Long> {
    Optional<ConsultationSchedule> findByPakarProfileId(Long pakarProfileId);
}

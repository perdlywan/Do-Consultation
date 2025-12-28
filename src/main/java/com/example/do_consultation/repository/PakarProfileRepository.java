package com.example.do_consultation.repository;

import com.example.do_consultation.entity.ConsultationSchedule;
import com.example.do_consultation.entity.PakarProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PakarProfileRepository  extends JpaRepository<PakarProfile, Long> {
    Optional<PakarProfile> findById(Long Id);
}

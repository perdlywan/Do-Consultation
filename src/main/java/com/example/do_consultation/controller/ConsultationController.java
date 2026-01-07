package com.example.do_consultation.controller;

import com.example.do_consultation.dto.request.AdminUpdateConsultationScheduleRequestDTO;
import com.example.do_consultation.dto.request.UserAddConsultationScheduleRequestDTO;
import com.example.do_consultation.service.ConsultationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/consultations")
@RequiredArgsConstructor
public class ConsultationController {
    private final ConsultationService consultationService;

    @PostMapping
    public void addConsultation(@RequestBody UserAddConsultationScheduleRequestDTO request) {
       consultationService.addConsultation(request);
    }

    @PatchMapping("/{id}")
    public void UpdateConsultation(@PathVariable Long id, @RequestBody AdminUpdateConsultationScheduleRequestDTO request) {
        consultationService.UpdateConsultationSchedule(request, id);
    }

    @GetMapping("/debug-auth")
    public ResponseEntity<?> debugAuth() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        Map<String, Object> result = new HashMap<>();
        result.put("username", auth.getName());
        result.put("authorities", auth.getAuthorities());
        result.put("principalClass", auth.getPrincipal().getClass().getName());

        return ResponseEntity.ok(result);
    }

}

package com.shelter.shelter_backend.controller;

import com.shelter.shelter_backend.dto.request.ConsultationRequest;
import com.shelter.shelter_backend.dto.response.ConsultationResponse;
import com.shelter.shelter_backend.service.ConsultationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/consultations")
@RequiredArgsConstructor
public class ConsultationController {
    private final ConsultationService consultationService;

    @PostMapping
    public ResponseEntity<ConsultationResponse> schedule(@Valid @RequestBody ConsultationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(consultationService.schedule(request));
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<ConsultationResponse>> getByClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(consultationService.getByClient(clientId));
    }

    @GetMapping("/date/{date}")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public ResponseEntity<List<ConsultationResponse>> getByDate(@PathVariable String date) {
        return ResponseEntity.ok(consultationService.getByDate(LocalDate.parse(date)));
    }

    @PatchMapping("/{id}/complete")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public ResponseEntity<ConsultationResponse> complete(@PathVariable Long id) {
        return ResponseEntity.ok(consultationService.complete(id));
    }
}
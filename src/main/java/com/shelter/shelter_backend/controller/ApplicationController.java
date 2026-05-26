package com.shelter.shelter_backend.controller;

import com.shelter.shelter_backend.dto.request.ApplicationRequest;
import com.shelter.shelter_backend.dto.response.ApplicationResponse;
import com.shelter.shelter_backend.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {
    private final ApplicationService applicationService;

    @PostMapping
    public ResponseEntity<ApplicationResponse> create(@RequestBody ApplicationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(applicationService.createApplication(request));
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<ApplicationResponse>> getByClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(applicationService.getClientApplications(clientId));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public ResponseEntity<ApplicationResponse> updateStatus(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(applicationService.updateStatus(id, status));
    }
}
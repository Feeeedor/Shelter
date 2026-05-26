package com.shelter.shelter_backend.controller;

import com.shelter.shelter_backend.dto.request.HelpOfferRequest;
import com.shelter.shelter_backend.dto.response.HelpOfferResponse;
import com.shelter.shelter_backend.enums.HelpOfferStatus;
import com.shelter.shelter_backend.service.HelpOfferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/help-offers")
@RequiredArgsConstructor
public class HelpOfferController {
    private final HelpOfferService helpOfferService;

    @PostMapping
    public ResponseEntity<HelpOfferResponse> create(@Valid @RequestBody HelpOfferRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(helpOfferService.create(request));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public ResponseEntity<HelpOfferResponse> updateStatus(@PathVariable Long id, @RequestParam HelpOfferStatus status) {
        return ResponseEntity.ok(helpOfferService.updateStatus(id, status));
    }
}
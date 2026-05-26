package com.shelter.shelter_backend.controller;

import com.shelter.shelter_backend.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {
    private final ReportService reportService;

    @GetMapping("/adoptions")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public ResponseEntity<byte[]> exportAdoptions(@RequestParam LocalDate from, @RequestParam LocalDate to) {
        byte[] csv = reportService.exportAdoptionsCsv(from, to);
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=adoptions_" + from + "_" + to + ".csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(csv);
    }
}
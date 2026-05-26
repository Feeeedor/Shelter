package com.shelter.shelter_backend.controller;

import com.shelter.shelter_backend.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/contract")
@RequiredArgsConstructor
public class ContractController {
    private final ContractService contractService;

    @GetMapping("/{applicationId}")
    public ResponseEntity<byte[]> downloadContract(@PathVariable Long applicationId) {
        byte[] pdf = contractService.generateContract(applicationId);
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=contract_" + applicationId + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
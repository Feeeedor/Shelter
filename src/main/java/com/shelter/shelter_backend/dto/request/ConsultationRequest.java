package com.shelter.shelter_backend.dto.request;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class ConsultationRequest {
    private Long clientId;
    private Long animalId; // может быть null
    private LocalDate date;
    private LocalTime time;
    private String purpose;
    private String notes;
}
package com.shelter.shelter_backend.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
public class ConsultationResponse {
    private Long id;
    private String clientName;
    private String animalName;
    private LocalDate date;
    private LocalTime time;
    private String purpose;
    private String status;
    private String notes;
}
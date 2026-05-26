package com.shelter.shelter_backend.dto.response;

import com.shelter.shelter_backend.enums.ProcedureType;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;

@Data
@Builder
public class MedicalRecordResponse {
    private Long id;
    private Long animalId;
    private String animalName;
    private LocalDate date;
    private ProcedureType procedureType;
    private String veterinarian;
    private String description;
    private Integer cost;
}
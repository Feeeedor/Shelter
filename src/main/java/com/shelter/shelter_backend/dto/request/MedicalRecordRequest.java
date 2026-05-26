package com.shelter.shelter_backend.dto.request;

import com.shelter.shelter_backend.enums.ProcedureType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class MedicalRecordRequest {
    @NotNull
    private Long animalId;

    @NotNull
    private LocalDate date;

    @NotNull
    private ProcedureType procedureType;

    @NotNull
    private String veterinarian;

    private String description;

    private Integer cost;
}
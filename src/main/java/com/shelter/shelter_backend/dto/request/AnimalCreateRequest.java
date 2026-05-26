package com.shelter.shelter_backend.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Data
public class AnimalCreateRequest {
    @NotBlank
    private String name;

    @NotBlank
    private String species;

    private String breed;

    @NotNull @Min(0) @Max(30)
    private Integer age;

    @NotBlank
    private String gender;

    private String description;
    private String history;
    private String behaviorNotes;

    @NotBlank
    private String status;
}
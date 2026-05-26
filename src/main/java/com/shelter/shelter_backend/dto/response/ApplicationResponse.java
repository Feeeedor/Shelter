package com.shelter.shelter_backend.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;

@Data @Builder
public class ApplicationResponse {
    private Long id;
    private String clientName;
    private String animalName;
    private String type;
    private String status;
    private LocalDate submissionDate;
    private LocalDate reviewDate;
    private String comment;
}
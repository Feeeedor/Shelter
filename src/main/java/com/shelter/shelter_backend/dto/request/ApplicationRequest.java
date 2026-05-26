package com.shelter.shelter_backend.dto.request;

import lombok.Data;

@Data
public class ApplicationRequest {
    private Long clientId;
    private Long animalId;
    private String type;
    private String comment;
}
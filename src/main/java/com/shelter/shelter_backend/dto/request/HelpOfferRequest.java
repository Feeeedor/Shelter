package com.shelter.shelter_backend.dto.request;

import com.shelter.shelter_backend.enums.HelpType;
import lombok.Data;
import jakarta.validation.constraints.NotNull;

@Data
public class HelpOfferRequest {
    @NotNull
    private Long clientId;

    @NotNull
    private HelpType type;

    private String description;
}
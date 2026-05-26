package com.shelter.shelter_backend.dto.response;

import com.shelter.shelter_backend.enums.HelpOfferStatus;
import com.shelter.shelter_backend.enums.HelpType;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;

@Data
@Builder
public class HelpOfferResponse {
    private Long id;
    private String clientName;
    private HelpType type;
    private String description;
    private HelpOfferStatus status;
    private LocalDate offerDate;
}
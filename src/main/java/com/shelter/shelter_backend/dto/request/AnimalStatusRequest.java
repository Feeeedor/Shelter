package com.shelter.shelter_backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AnimalStatusRequest {
    @NotBlank(message = "Новый статус обязателен")
    private String status;
}
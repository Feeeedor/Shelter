package com.shelter.shelter_backend.controller;

import com.shelter.shelter_backend.dto.request.AnimalCreateRequest;
import com.shelter.shelter_backend.dto.request.AnimalStatusRequest;
import com.shelter.shelter_backend.dto.response.AnimalDto;
import com.shelter.shelter_backend.service.AnimalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/animals")
@RequiredArgsConstructor
public class AnimalController {

    private final AnimalService animalService;

    // Публичные эндпоинты
    @GetMapping("/public/list")
    public ResponseEntity<List<AnimalDto>> getAvailableAnimals() {
        return ResponseEntity.ok(animalService.getAllAvailable());
    }

    @GetMapping("/public/{id}")
    public ResponseEntity<AnimalDto> getAnimal(@PathVariable Long id) {
        return ResponseEntity.ok(animalService.findById(id));
    }

    // Эндпоинты для сотрудников и админов
    @PostMapping("/admin")
    @PreAuthorize("hasAnyRole('EMPLOYEE', 'ADMIN')")
    public ResponseEntity<AnimalDto> createAnimal(@Valid @RequestBody AnimalCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(animalService.createAnimal(request));
    }

    @PutMapping("/admin/{id}")
    @PreAuthorize("hasAnyRole('EMPLOYEE', 'ADMIN')")
    public ResponseEntity<AnimalDto> updateAnimal(@PathVariable Long id, @Valid @RequestBody AnimalCreateRequest request) {
        return ResponseEntity.ok(animalService.updateAnimal(id, request));
    }

    // НОВЫЙ МЕТОД: изменение статуса животного
    @PatchMapping("/admin/{id}/status")
    @PreAuthorize("hasAnyRole('EMPLOYEE', 'ADMIN')")
    public ResponseEntity<AnimalDto> updateAnimalStatus(
            @PathVariable Long id,
            @Valid @RequestBody AnimalStatusRequest request) {
        return ResponseEntity.ok(animalService.updateStatus(id, request.getStatus()));
    }

    @DeleteMapping("/admin/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteAnimal(@PathVariable Long id) {
        animalService.deleteAnimal(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/admin/list")
    @PreAuthorize("hasAnyRole('EMPLOYEE', 'ADMIN')")
    public ResponseEntity<List<AnimalDto>> getAllAnimals() {
        return ResponseEntity.ok(animalService.getAllAnimals()); // метод должен быть в сервисе
    }


}
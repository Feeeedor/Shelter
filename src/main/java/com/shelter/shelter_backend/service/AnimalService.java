package com.shelter.shelter_backend.service;

import com.shelter.shelter_backend.dto.request.AnimalCreateRequest;
import com.shelter.shelter_backend.dto.response.AnimalDto;
import com.shelter.shelter_backend.entity.Animal;
import com.shelter.shelter_backend.repository.AnimalRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnimalService {
    private final AnimalRepository animalRepository;

    public List<AnimalDto> getAllAvailable() {
        return animalRepository.findByStatus("Готов к знакомству")
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    public AnimalDto createAnimal(AnimalCreateRequest request) {
        Animal animal = Animal.builder()
                .name(request.getName())
                .species(request.getSpecies())
                .breed(request.getBreed())
                .age(request.getAge())
                .gender(request.getGender())
                .description(request.getDescription())
                .history(request.getHistory())
                .behaviorNotes(request.getBehaviorNotes())
                .status(request.getStatus())
                .admissionDate(LocalDate.now())
                .build();
        animal = animalRepository.save(animal);
        return toDto(animal);
    }

    // update, delete, findById и другие методы

    private AnimalDto toDto(Animal animal) {
        return AnimalDto.builder()
                .id(animal.getId())
                .name(animal.getName())
                .species(animal.getSpecies())
                .breed(animal.getBreed())
                .age(animal.getAge())
                .gender(animal.getGender())
                .description(animal.getDescription())
                .status(animal.getStatus())
                .admissionDate(animal.getAdmissionDate())
                .build();
    }

    @Transactional
    public AnimalDto updateStatus(Long id, String newStatus) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Animal not found with id: " + id));
        animal.setStatus(newStatus);
        animal = animalRepository.save(animal);
        return toDto(animal);
    }

    public AnimalDto findById(Long id) {
        return null;
    }

    public AnimalDto updateAnimal(Long id, @Valid AnimalCreateRequest request) {
        return null;
    }

    public void deleteAnimal(Long id) {

    }
}
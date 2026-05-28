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

    /**
     * Получить всех животных (для админ-панели)
     */
    public List<AnimalDto> getAllAnimals() {
        return animalRepository.findAll()
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    /**
     * Получить только доступных для усыновления животных (статус "Готов к знакомству")
     */
    public List<AnimalDto> getAllAvailable() {
        return animalRepository.findByStatus("Готов к знакомству")
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    /**
     * Найти животное по ID
     */
    public AnimalDto findById(Long id) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Животное не найдено с id: " + id));
        return toDto(animal);
    }

    /**
     * Создать новое животное
     */
    @Transactional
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

    /**
     * Обновить данные животного
     */
    @Transactional
    public AnimalDto updateAnimal(Long id, @Valid AnimalCreateRequest request) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Животное не найдено с id: " + id));
        animal.setName(request.getName());
        animal.setSpecies(request.getSpecies());
        animal.setBreed(request.getBreed());
        animal.setAge(request.getAge());
        animal.setGender(request.getGender());
        animal.setDescription(request.getDescription());
        animal.setHistory(request.getHistory());
        animal.setBehaviorNotes(request.getBehaviorNotes());
        animal.setStatus(request.getStatus());
        animal = animalRepository.save(animal);
        return toDto(animal);
    }

    /**
     * Изменить статус животного (для админ-панели)
     */
    @Transactional
    public AnimalDto updateStatus(Long id, String newStatus) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Animal not found with id: " + id));
        animal.setStatus(newStatus);
        animal = animalRepository.save(animal);
        return toDto(animal);
    }

    /**
     * Удалить животное (только для ADMIN)
     */
    @Transactional
    public void deleteAnimal(Long id) {
        if (!animalRepository.existsById(id)) {
            throw new RuntimeException("Животное не найдено с id: " + id);
        }
        animalRepository.deleteById(id);
    }

    /**
     * Маппинг Entity -> DTO
     */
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


}
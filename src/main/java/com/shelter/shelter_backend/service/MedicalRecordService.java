package com.shelter.shelter_backend.service;

import com.shelter.shelter_backend.dto.request.MedicalRecordRequest;
import com.shelter.shelter_backend.dto.response.MedicalRecordResponse;
import com.shelter.shelter_backend.entity.Animal;
import com.shelter.shelter_backend.entity.MedicalRecord;
import com.shelter.shelter_backend.repository.AnimalRepository;
import com.shelter.shelter_backend.repository.MedicalRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final AnimalRepository animalRepository;

    @Transactional
    public MedicalRecordResponse addMedicalRecord(MedicalRecordRequest request) {
        Animal animal = animalRepository.findById(request.getAnimalId())
                .orElseThrow(() -> new RuntimeException("Animal not found with id: " + request.getAnimalId()));

        MedicalRecord record = MedicalRecord.builder()
                .animal(animal)
                .date(request.getDate())
                .procedureType(request.getProcedureType())
                .veterinarian(request.getVeterinarian())
                .description(request.getDescription())
                .cost(request.getCost())
                .build();

        record = medicalRecordRepository.save(record);
        return toResponse(record);
    }

    @Transactional(readOnly = true)
    public List<MedicalRecordResponse> getMedicalRecordsByAnimal(Long animalId) {
        // Проверка существования животного (опционально)
        if (!animalRepository.existsById(animalId)) {
            throw new RuntimeException("Animal not found with id: " + animalId);
        }
        return medicalRecordRepository.findByAnimalIdOrderByDateDesc(animalId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteMedicalRecord(Long id) {
        if (!medicalRecordRepository.existsById(id)) {
            throw new RuntimeException("Medical record not found with id: " + id);
        }
        medicalRecordRepository.deleteById(id);
    }

    private MedicalRecordResponse toResponse(MedicalRecord record) {
        return MedicalRecordResponse.builder()
                .id(record.getId())
                .animalId(record.getAnimal().getId())
                .animalName(record.getAnimal().getName())
                .date(record.getDate())
                .procedureType(record.getProcedureType())
                .veterinarian(record.getVeterinarian())
                .description(record.getDescription())
                .cost(record.getCost())
                .build();
    }
}
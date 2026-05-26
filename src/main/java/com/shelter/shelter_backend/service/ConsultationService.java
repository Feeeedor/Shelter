package com.shelter.shelter_backend.service;

import com.shelter.shelter_backend.dto.request.ConsultationRequest;
import com.shelter.shelter_backend.dto.response.ConsultationResponse;
import com.shelter.shelter_backend.entity.Animal;
import com.shelter.shelter_backend.entity.Client;
import com.shelter.shelter_backend.entity.Consultation;
import com.shelter.shelter_backend.repository.AnimalRepository;
import com.shelter.shelter_backend.repository.ClientRepository;
import com.shelter.shelter_backend.repository.ConsultationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConsultationService {
    private final ConsultationRepository consultationRepository;
    private final ClientRepository clientRepository;
    private final AnimalRepository animalRepository;

    public ConsultationResponse schedule(ConsultationRequest request) {
        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));
        Animal animal = request.getAnimalId() != null ? animalRepository.findById(request.getAnimalId()).orElse(null) : null;
        Consultation consultation = Consultation.builder()
                .client(client)
                .animal(animal)
                .date(request.getDate())
                .time(request.getTime())
                .purpose(request.getPurpose())
                .status("scheduled")
                .notes(request.getNotes())
                .build();
        consultation = consultationRepository.save(consultation);
        return toResponse(consultation);
    }

    public List<ConsultationResponse> getByClient(Long clientId) {
        return consultationRepository.findByClientId(clientId).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    public List<ConsultationResponse> getByDate(LocalDate date) {
        return consultationRepository.findByDate(date).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    public ConsultationResponse complete(Long id) {
        Consultation consultation = consultationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultation not found"));
        consultation.setStatus("completed");
        consultation = consultationRepository.save(consultation);
        return toResponse(consultation);
    }

    private ConsultationResponse toResponse(Consultation c) {
        return ConsultationResponse.builder()
                .id(c.getId())
                .clientName(c.getClient().getFullName())
                .animalName(c.getAnimal() != null ? c.getAnimal().getName() : null)
                .date(c.getDate())
                .time(c.getTime())
                .purpose(c.getPurpose())
                .status(c.getStatus())
                .notes(c.getNotes())
                .build();
    }
}
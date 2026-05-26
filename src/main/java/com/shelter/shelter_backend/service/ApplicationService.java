package com.shelter.shelter_backend.service;

import com.shelter.shelter_backend.dto.request.ApplicationRequest;
import com.shelter.shelter_backend.dto.response.ApplicationResponse;
import com.shelter.shelter_backend.entity.AdoptionApplication;
import com.shelter.shelter_backend.repository.AdoptionApplicationRepository;
import com.shelter.shelter_backend.repository.AnimalRepository;
import com.shelter.shelter_backend.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ApplicationService {
    private final AdoptionApplicationRepository applicationRepository;
    private final ClientRepository clientRepository;
    private final AnimalRepository animalRepository;

    @Transactional
    public ApplicationResponse createApplication(ApplicationRequest request) {
        var client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));
        var animal = request.getAnimalId() != null ? animalRepository.findById(request.getAnimalId()).orElse(null) : null;
        var app = AdoptionApplication.builder()
                .client(client)
                .animal(animal)
                .type(request.getType())
                .status("Новая")
                .submissionDate(LocalDate.now())
                .comment(request.getComment())
                .build();
        app = applicationRepository.save(app);
        return toResponse(app);
    }

    public List<ApplicationResponse> getClientApplications(Long clientId) {
        return applicationRepository.findByClientId(clientId)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public ApplicationResponse updateStatus(Long id, String newStatus) {
        var app = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        app.setStatus(newStatus);
        app.setReviewDate(LocalDate.now());
        app = applicationRepository.save(app);
        return toResponse(app);
    }

    private ApplicationResponse toResponse(AdoptionApplication app) {
        return ApplicationResponse.builder()
                .id(app.getId())
                .clientName(app.getClient().getFullName())
                .animalName(app.getAnimal() != null ? app.getAnimal().getName() : null)
                .type(app.getType())
                .status(app.getStatus())
                .submissionDate(app.getSubmissionDate())
                .reviewDate(app.getReviewDate())
                .comment(app.getComment())
                .build();
    }
}
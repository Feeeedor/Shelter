package com.shelter.shelter_backend.service;

import com.shelter.shelter_backend.entity.AdoptionApplication;
import com.shelter.shelter_backend.repository.AdoptionApplicationRepository;
import com.shelter.shelter_backend.repository.AnimalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {
    private final AdoptionApplicationRepository applicationRepository;
    private final AnimalRepository animalRepository;

    public byte[] exportAdoptionsCsv(LocalDate from, LocalDate to) {
        List<AdoptionApplication> apps = applicationRepository.findBySubmissionDateBetween(from, to);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (PrintWriter writer = new PrintWriter(new OutputStreamWriter(out, StandardCharsets.UTF_8))) {
            writer.println("ID,Тип,Статус,Дата подачи,Клиент,Животное");
            for (AdoptionApplication app : apps) {
                writer.printf("%d,%s,%s,%s,%s,%s\n",
                        app.getId(),
                        app.getType(),
                        app.getStatus(),
                        app.getSubmissionDate(),
                        app.getClient().getFullName(),
                        app.getAnimal() != null ? app.getAnimal().getName() : "");
            }
        }
        return out.toByteArray();
    }
}
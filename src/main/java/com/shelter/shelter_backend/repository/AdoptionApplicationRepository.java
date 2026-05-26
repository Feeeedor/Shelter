package com.shelter.shelter_backend.repository;

import com.shelter.shelter_backend.entity.AdoptionApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface AdoptionApplicationRepository extends JpaRepository<AdoptionApplication, Long> {
    List<AdoptionApplication> findByClientId(Long clientId);
    List<AdoptionApplication> findByAnimalId(Long animalId);
    List<AdoptionApplication> findByStatus(String status);
    List<AdoptionApplication> findBySubmissionDateBetween(LocalDate from, LocalDate to);
}
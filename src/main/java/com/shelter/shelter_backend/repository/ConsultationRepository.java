package com.shelter.shelter_backend.repository;

import com.shelter.shelter_backend.entity.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    List<Consultation> findByClientId(Long clientId);
    List<Consultation> findByDate(LocalDate date);
    List<Consultation> findByStatus(String status);
}
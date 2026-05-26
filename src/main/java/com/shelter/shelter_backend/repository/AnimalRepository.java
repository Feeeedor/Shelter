package com.shelter.shelter_backend.repository;

import com.shelter.shelter_backend.entity.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Long> {
    List<Animal> findByStatus(String status);
    List<Animal> findBySpeciesAndStatus(String species, String status);
}
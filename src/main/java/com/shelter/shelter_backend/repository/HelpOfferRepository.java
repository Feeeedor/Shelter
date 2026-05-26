package com.shelter.shelter_backend.repository;

import com.shelter.shelter_backend.entity.HelpOffer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HelpOfferRepository extends JpaRepository<HelpOffer, Long> {
    List<HelpOffer> findByClientId(Long clientId);
    List<HelpOffer> findByStatus(String status);
}
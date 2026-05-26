package com.shelter.shelter_backend.service;

import com.shelter.shelter_backend.dto.request.HelpOfferRequest;
import com.shelter.shelter_backend.dto.response.HelpOfferResponse;
import com.shelter.shelter_backend.entity.Client;
import com.shelter.shelter_backend.entity.HelpOffer;
import com.shelter.shelter_backend.enums.HelpOfferStatus;
import com.shelter.shelter_backend.repository.ClientRepository;
import com.shelter.shelter_backend.repository.HelpOfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class HelpOfferService {
    private final HelpOfferRepository helpOfferRepository;
    private final ClientRepository clientRepository;

    public HelpOfferResponse create(HelpOfferRequest request) {
        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));
        HelpOffer offer = HelpOffer.builder()
                .client(client)
                .type(request.getType())
                .description(request.getDescription())
                .status(HelpOfferStatus.PROPOSED)
                .offerDate(LocalDate.now())
                .build();
        offer = helpOfferRepository.save(offer);
        return toResponse(offer);
    }

    private HelpOfferResponse toResponse(HelpOffer offer) {
        return null;
    }

    public HelpOfferResponse updateStatus(Long id, HelpOfferStatus status) {
        HelpOffer offer = helpOfferRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("HelpOffer not found"));
        offer.setStatus(status);
        offer = helpOfferRepository.save(offer);
        return toResponse(offer);
    }

    // остальные методы (getByClient и т.д.)
}
package com.shelter.shelter_backend.entity;

import com.shelter.shelter_backend.enums.HelpOfferStatus;
import com.shelter.shelter_backend.enums.HelpType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "help_offers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HelpOffer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;



    @Column(length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    private HelpType type;
    @Enumerated(EnumType.STRING)
    private HelpOfferStatus status; // Предложена, Принята, Отменена

    private LocalDate offerDate;
}
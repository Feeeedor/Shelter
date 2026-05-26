package com.shelter.shelter_backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "consultations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "animal_id")
    private Animal animal;

    private LocalDate date;

    private LocalTime time;

    private String purpose;

    private String status; // scheduled, completed, cancelled

    @Column(length = 1000)
    private String notes;
}
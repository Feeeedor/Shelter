package com.shelter.shelter_backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "applications")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdoptionApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne
    @JoinColumn(name = "animal_id")
    private Animal animal;

    @Column(nullable = false)
    private String type; // Усыновление, Передача в приют, Помощь

    @Column(nullable = false)
    private String status; // Новая, В обработке, Одобрена, Отклонена, Завершена

    private LocalDate submissionDate;

    private LocalDate reviewDate;

    private String comment;
}

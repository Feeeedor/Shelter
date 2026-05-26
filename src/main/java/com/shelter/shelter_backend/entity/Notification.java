package com.shelter.shelter_backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @Column(nullable = false)
    private String type; // REGISTRATION, REMINDER, STATUS_CHANGE, CONTRACT

    @Column(nullable = false, length = 2000)
    private String content;

    @Column(nullable = false)
    private String status; // SENT, DELIVERED, READ, ERROR

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime sentAt;
}
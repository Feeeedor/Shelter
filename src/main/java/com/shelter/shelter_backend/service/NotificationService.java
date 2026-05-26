package com.shelter.shelter_backend.service;

import com.shelter.shelter_backend.dto.response.NotificationResponse;
import com.shelter.shelter_backend.entity.Client;
import com.shelter.shelter_backend.entity.Notification;
import com.shelter.shelter_backend.repository.ClientRepository;
import com.shelter.shelter_backend.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;
    private final ClientRepository clientRepository;

    @Transactional
    public NotificationResponse createNotification(Long clientId, String type, String content) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        Notification notification = Notification.builder()
                .client(client)
                .type(type)
                .content(content)
                .status("SENT")
                .createdAt(LocalDateTime.now())
                .sentAt(LocalDateTime.now())
                .build();
        notification = notificationRepository.save(notification);
        return toResponse(notification);
    }

    public List<NotificationResponse> getClientNotifications(Long clientId) {
        return notificationRepository.findByClientIdOrderByCreatedAtDesc(clientId)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public NotificationResponse markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        notification.setStatus("READ");
        notification = notificationRepository.save(notification);
        return toResponse(notification);
    }

    private NotificationResponse toResponse(Notification n) {
        return NotificationResponse.builder()
                .id(n.getId())
                .clientName(n.getClient().getFullName())
                .type(n.getType())
                .content(n.getContent())
                .status(n.getStatus())
                .createdAt(n.getCreatedAt())
                .sentAt(n.getSentAt())
                .build();
    }
}
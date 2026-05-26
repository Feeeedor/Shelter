package com.shelter.shelter_backend.service;

import com.shelter.shelter_backend.dto.response.NotificationResponse;
import com.shelter.shelter_backend.entity.Client;
import com.shelter.shelter_backend.entity.Notification;
import com.shelter.shelter_backend.enums.NotificationStatus;
import com.shelter.shelter_backend.enums.NotificationType;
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

    // Создание и «отправка» уведомления (сейчас просто сохраняем в БД)
    @Transactional
    public NotificationResponse createNotification(Long clientId, NotificationType type, String content) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found with id: " + clientId));

        Notification notification = Notification.builder()
                .client(client)
                .type(type)
                .content(content)
                .status(NotificationStatus.SENT)   // имитация отправки
                .createdAt(LocalDateTime.now())
                .sentAt(LocalDateTime.now())
                .build();

        notification = notificationRepository.save(notification);
        return toResponse(notification);
    }

    // Получить все уведомления клиента (от новых к старым)
    @Transactional(readOnly = true)
    public List<NotificationResponse> getClientNotifications(Long clientId) {
        // Проверка существования клиента (опционально)
        if (!clientRepository.existsById(clientId)) {
            throw new RuntimeException("Client not found with id: " + clientId);
        }
        return notificationRepository.findByClientIdOrderByCreatedAtDesc(clientId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // Отметить уведомление как прочитанное
    @Transactional
    public NotificationResponse markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + notificationId));
        notification.setStatus(NotificationStatus.READ);
        notification = notificationRepository.save(notification);
        return toResponse(notification);
    }

    // Вспомогательный метод для преобразования Entity -> Response
    private NotificationResponse toResponse(Notification notification) {
        return NotificationResponse.builder()
                .id(notification.getId())
                .clientName(notification.getClient().getFullName())
                .type(notification.getType())
                .content(notification.getContent())
                .status(notification.getStatus())
                .createdAt(notification.getCreatedAt())
                .sentAt(notification.getSentAt())
                .build();
    }
}
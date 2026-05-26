package com.shelter.shelter_backend.controller;

import com.shelter.shelter_backend.dto.response.NotificationResponse;
import com.shelter.shelter_backend.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // Получить уведомления текущего клиента (добавить проверку прав через SecurityContext)
    @GetMapping("/client/{clientId}")
    @PreAuthorize("hasRole('ADMIN') or @securityService.isOwner(#clientId)") // или просто авторизован, но проверка через сервис
    public ResponseEntity<List<NotificationResponse>> getClientNotifications(@PathVariable Long clientId) {
        return ResponseEntity.ok(notificationService.getClientNotifications(clientId));
    }

    // Отметить как прочитанное (доступно владельцу уведомления или сотруднику)
    @PatchMapping("/{id}/read")
    @PreAuthorize("hasRole('EMPLOYEE') or @securityService.isNotificationOwner(#id, authentication)")
    public ResponseEntity<NotificationResponse> markAsRead(@PathVariable Long id) {
        return ResponseEntity.ok(notificationService.markAsRead(id));
    }
}
package com.shelter.shelter_backend.controller;

import com.shelter.shelter_backend.dto.response.NotificationResponse;
import com.shelter.shelter_backend.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService notificationService;

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<NotificationResponse>> getClientNotifications(@PathVariable Long clientId) {
        return ResponseEntity.ok(notificationService.getClientNotifications(clientId));
    }

    @PatchMapping("/{id}/read")
    public ResponseEntity<NotificationResponse> markAsRead(@PathVariable Long id) {
        return ResponseEntity.ok(notificationService.markAsRead(id));
    }
}
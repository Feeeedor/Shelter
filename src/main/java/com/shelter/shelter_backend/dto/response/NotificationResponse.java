package com.shelter.shelter_backend.dto.response;

import com.shelter.shelter_backend.enums.NotificationStatus;
import com.shelter.shelter_backend.enums.NotificationType;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class NotificationResponse {
    private Long id;
    private String clientName;
    private NotificationType type;
    private String content;
    private NotificationStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime sentAt;
}
package com.shelter.shelter_backend.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data @Builder
public class NotificationResponse {
    private Long id;
    private String clientName;
    private String type;
    private String content;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime sentAt;
}
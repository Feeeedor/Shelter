package com.shelter.shelter_backend.enums;

public enum NotificationStatus {
    SENT("Отправлено"),
    DELIVERED("Доставлено"),
    READ("Прочитано"),
    ERROR("Ошибка");

    private final String displayName;
    NotificationStatus(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
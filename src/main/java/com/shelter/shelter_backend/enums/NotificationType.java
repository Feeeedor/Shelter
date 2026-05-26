package com.shelter.shelter_backend.enums;

public enum NotificationType {
    REGISTRATION("Регистрация"),
    REMINDER("Напоминание"),
    STATUS_CHANGE("Изменение статуса"),
    CONTRACT("Договор");

    private final String displayName;
    NotificationType(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
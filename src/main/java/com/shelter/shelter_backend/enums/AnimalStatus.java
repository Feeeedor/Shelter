package com.shelter.shelter_backend.enums;

public enum AnimalStatus {
    QUARANTINE("На карантине"),
    READY("Готов к знакомству"),
    MEETING("На знакомстве"),
    RESERVED("Зарезервирован"),
    ADOPTED("Усыновлен"),
    TRANSFERRED("Передан другому приюту"),
    RETURNED("Возвращен хозяину"),
    DIED("Умер в приюте");

    private final String displayName;
    AnimalStatus(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
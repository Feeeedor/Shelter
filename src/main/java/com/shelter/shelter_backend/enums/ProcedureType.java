package com.shelter.shelter_backend.enums;

public enum ProcedureType {
    VACCINATION("Вакцинация"),
    CHECKUP("Осмотр"),
    STERILIZATION("Стерилизация"),
    TREATMENT("Лечение");

    private final String displayName;

    ProcedureType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
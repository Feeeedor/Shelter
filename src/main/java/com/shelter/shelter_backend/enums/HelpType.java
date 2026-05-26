package com.shelter.shelter_backend.enums;

public enum HelpType {
    FINANCIAL("Денежная"),
    GOODS("Вещевая"),
    FOOD("Корм"),
    VOLUNTEERING("Волонтерство");

    private final String displayName;
    HelpType(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
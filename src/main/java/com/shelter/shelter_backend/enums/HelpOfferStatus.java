package com.shelter.shelter_backend.enums;

public enum HelpOfferStatus {
    PROPOSED("Предложена"),
    ACCEPTED("Принята"),
    CANCELLED("Отменена");

    private final String displayName;
    HelpOfferStatus(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
package org.example;

public enum PriorityLevel {
    RED(1, "Emergjencë kritike"),
    ORANGE(2, "Emergjencë e lartë"),
    YELLOW(3, "Emergjencë e moderuar"),
    GREEN(4, "Jo urgjent"),
    BLUE(5, "Konsultë");

    private final int code;
    private final String description;

    PriorityLevel(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static PriorityLevel fromSymptoms(String symptoms, int painLevel) {
        if (symptoms.contains("kardiake") || painLevel >= 9) {
            return RED;
        } else if (painLevel >= 7) {
            return ORANGE;
        } else if (painLevel >= 5) {
            return YELLOW;
        } else if (painLevel >= 3) {
            return GREEN;
        } else {
            return BLUE;
        }
    }
}
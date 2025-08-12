package dev.himanshu.enums;

public enum Season {
    WINTER("Cold"),
    SPRING("Warm"),
    SUMMER("Hot"),
    FALL("Cool");

    private String description;

    Season(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
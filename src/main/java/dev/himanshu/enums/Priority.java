package dev.himanshu.enums;

public enum Priority {

    LOW, MEDIUM, HIGH;

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}

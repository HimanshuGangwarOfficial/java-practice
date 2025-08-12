package dev.himanshu.records;

import java.util.Objects;

public record Student(String name, String address) {

    /*public Student(String name, String address) {
        this.name = name;
        this.address = address;
    }*/

    public Student {
        Objects.requireNonNull(name);
        Objects.requireNonNull(address);
    }

    public Student(String name) {
        this(name, "Unknown");
    }
}

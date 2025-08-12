package dev.himanshu.designpatterns.creational.prototype.concreteprototype;

import dev.himanshu.designpatterns.creational.prototype.abstractprototype.Document;

public class Resume implements Document {

    private final String name;
    private final String content;

    public Resume(String name, String content) {
        this.name = name;
        this.content = content;
    }

    @Override
    public Resume clone() {
        return new Resume(name, content);
    }

    @Override
    public void print() {
        System.out.println("Resume: " + name + "\n" + content);
    }
}

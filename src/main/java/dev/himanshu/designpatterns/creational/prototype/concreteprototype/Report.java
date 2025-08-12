package dev.himanshu.designpatterns.creational.prototype.concreteprototype;

import dev.himanshu.designpatterns.creational.prototype.abstractprototype.Document;


public class Report implements Document {

    private final String title;
    private final String content;

    public Report(String title, String content) {
        this.title = title;
        this.content = content;
    }

    @Override
    public Report clone() {
        return new Report(title, content);
    }

    @Override
    public void print() {
        System.out.println("Report: " + title + "\n" + content);
    }
}

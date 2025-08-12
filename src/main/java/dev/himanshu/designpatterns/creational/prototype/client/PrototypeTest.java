package dev.himanshu.designpatterns.creational.prototype.client;

import dev.himanshu.designpatterns.creational.prototype.abstractprototype.Document;
import dev.himanshu.designpatterns.creational.prototype.concreteprototype.Report;
import dev.himanshu.designpatterns.creational.prototype.concreteprototype.Resume;
import dev.himanshu.designpatterns.creational.prototype.prototyperegistry.DocumentRegistry;

public class PrototypeTest {

    public static void main(String[] args) {
        // Register prototype documents
        DocumentRegistry.addPrototype("resume", new Resume("Default Resume", "Objective: Seeking a job"));
        DocumentRegistry.addPrototype("report", new Report("Default Report", "This is a standard report"));

        // Clone and customize
        Document resume1 = DocumentRegistry.getPrototype("resume");
        Document report1 = DocumentRegistry.getPrototype("report");

        // Use the clones
        resume1.print();
        report1.print();

        // Clone again to make a different copy
        Document resume2 = DocumentRegistry.getPrototype("resume");
        resume2.print();
    }
}

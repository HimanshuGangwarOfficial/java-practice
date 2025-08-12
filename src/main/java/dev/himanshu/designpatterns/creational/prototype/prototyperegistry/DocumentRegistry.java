package dev.himanshu.designpatterns.creational.prototype.prototyperegistry;

import dev.himanshu.designpatterns.creational.prototype.abstractprototype.Document;

import java.util.HashMap;
import java.util.Map;

public class DocumentRegistry {

    private static final Map<String, Document> prototypes = new HashMap<>();

    public static void addPrototype(String type, Document prototype) {
        prototypes.put(type.toLowerCase(), prototype);
    }

    public static Document getPrototype(String type) {
        Document prototype = prototypes.get(type.toLowerCase());
        return (prototype != null) ? prototype.clone() : null;
    }
}

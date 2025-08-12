package dev.himanshu.designpatterns.SOLID.L;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void letBirdsFly(List<Bird> birds) {
        for(Bird bird: birds) {
            bird.fly();
        }
    }

    public static void main(String[] args) {
        List<Bird> birds = new ArrayList<Bird>();
        birds.add(new Bird());
        birds.add(new Swan());
        birds.add(new Penguin()); // Violating the Functionality and hence Liskov Substitution Principle
        letBirdsFly(birds);
    }
}

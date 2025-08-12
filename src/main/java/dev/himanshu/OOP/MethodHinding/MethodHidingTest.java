package dev.himanshu.OOP.MethodHinding;


class Animal {
    static void speak() {
        System.out.println("Animal speaks");
    }
}

class Dog extends Animal {
    static void speak() {
        System.out.println("Dog barks");
    }
}

public class MethodHidingTest {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.speak();  // Which speak() is called?
    }
}
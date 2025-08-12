package dev.himanshu.designpatterns.SOLID.L;

public class Swan extends Bird{

    @Override
    public void eat() {
        System.out.println("OMG! I can eat pizza!");
    }

    @Override
    public void fly() {
        System.out.println("I believe I can fly!");
    }
}

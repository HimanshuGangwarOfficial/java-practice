package dev.himanshu.designpatterns.creational.factory.example2.abstractproduct;

public abstract class Pizza {

    public abstract void addIngredients();

    public void bakePizza() {
        System.out.println("Pizza baked at 400 for 20 minutes.");
    }
}

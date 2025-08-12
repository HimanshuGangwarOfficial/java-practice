package dev.himanshu.designpatterns.creational.factory.example2.concreteproduct;

import dev.himanshu.designpatterns.creational.factory.example2.abstractproduct.Pizza;

public class PepperoniPizza extends Pizza {

    @Override
    public void addIngredients() {
        System.out.println("Preparing ingredients for pepperoni pizza.");
    }
}

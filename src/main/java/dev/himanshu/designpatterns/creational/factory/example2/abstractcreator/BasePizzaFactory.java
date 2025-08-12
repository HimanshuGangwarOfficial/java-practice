package dev.himanshu.designpatterns.creational.factory.example2.abstractcreator;

import dev.himanshu.designpatterns.creational.factory.example2.abstractproduct.Pizza;

public abstract class BasePizzaFactory {

    public abstract Pizza createPizza(String type);
}

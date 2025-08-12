package dev.himanshu.designpatterns.creational.factory.example2.client;

import dev.himanshu.designpatterns.creational.factory.example2.abstractcreator.BasePizzaFactory;
import dev.himanshu.designpatterns.creational.factory.example2.abstractproduct.Pizza;
import dev.himanshu.designpatterns.creational.factory.example2.concretecreator.PizzaFactory;

public class PizzaFactoryTest {
    public static void main(String[] args) {
        BasePizzaFactory pizzaFactory = new PizzaFactory();
        Pizza cheesePizza = pizzaFactory.createPizza("cheese");
        Pizza veggiePizza = pizzaFactory.createPizza("veggie");
    }
}

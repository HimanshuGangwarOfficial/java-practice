package dev.himanshu.designpatterns.creational.factory.example2.concretecreator;

import dev.himanshu.designpatterns.creational.factory.example2.abstractcreator.BasePizzaFactory;
import dev.himanshu.designpatterns.creational.factory.example2.abstractproduct.Pizza;
import dev.himanshu.designpatterns.creational.factory.example2.concreteproduct.CheesePizza;
import dev.himanshu.designpatterns.creational.factory.example2.concreteproduct.PepperoniPizza;
import dev.himanshu.designpatterns.creational.factory.example2.concreteproduct.VeggiePizza;

public class PizzaFactory extends BasePizzaFactory {
    @Override
    public Pizza createPizza(String type) {
        Pizza pizza = switch (type.toLowerCase()) {
            case "cheese" -> new CheesePizza();
            case "pepperoni" -> new PepperoniPizza();
            case "veggie" -> new VeggiePizza();
            default -> throw new IllegalArgumentException("No such pizza.");
        };
        pizza.addIngredients();
        pizza.bakePizza();
        return pizza;
    }
}

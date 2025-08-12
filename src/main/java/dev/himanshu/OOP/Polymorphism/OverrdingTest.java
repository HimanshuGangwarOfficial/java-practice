package dev.himanshu.OOP.Polymorphism;

public class OverrdingTest {
    public static void main(String[] args) {

        Animal animal1 = new Animal();
        Animal animal2 = new CarnivoresAnimal();
        Animal animal3 = new Dog();
        CarnivoresAnimal animal4 = new Dog();

        animal2.eat();
        animal3.eat();

//        animal3.bark()  // Compile time error

        /*
        *  Newly added method in the child can not be called with Parent reference
        * */
    }
}

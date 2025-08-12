package dev.himanshu.OOP.Polymorphism;

public class OverloadingTest {

    public static void main(String[] args) {
        Overloading t = new Overloading();

        Dog dog = new Dog();
        Animal animal = new Dog();

        t.doSomething(dog); // Dog version
        t.doSomething(animal); //Animal version

        /*
         * Java chooses overloaded methods at compile-time, based on the declared type of the argument.
         * Even though animal refers to a Dog, the method doSomething(Animal) is selected because the declared type is Animal.
         * */

        /*
        * Note: It tries to find exact parameter type at compile time , in all the overloaded methods.
        * If not able to find then it will get matched with immediate Super class
        * i.e. if you comment this method doSomething(Dog d) from Overloading class then t.doSomething(dog) call the void doSomething(NonVegiterianAnimal a)
        * which is immediate super of Dog.
        * */
    }
}

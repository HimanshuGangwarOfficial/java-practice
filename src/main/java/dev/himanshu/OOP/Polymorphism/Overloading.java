package dev.himanshu.OOP.Polymorphism;

public class Overloading {

    void doSomething(Animal a) {
        System.out.println("Animal version");
    }

    void doSomething(CarnivoresAnimal a) {
        System.out.println("Animal version");
    }

    void doSomething(Dog d) {
        System.out.println("Dog version");
    }



    /*
    * Changing Data Types Of The Arguments
    * */
    public String convertToString(int number) {
        return String.valueOf(number);
    }

    public int convertToInt(String str) {
        return Integer.parseInt(str);
    }

    /*
     * Changing The Number Of Parameters
     * */

    public double calculateArea(double length, double width) {
        return length * width;
    }

    public double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }

}

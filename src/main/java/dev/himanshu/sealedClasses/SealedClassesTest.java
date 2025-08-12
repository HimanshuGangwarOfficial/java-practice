package dev.himanshu.sealedClasses;

import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;

public class SealedClassesTest {

    public static void main(String[] args) {

        Vehicle car = new Car(5, "HR26AA0001");
        Vehicle truck = new Truck(1000, "UP25DB0202");

        System.out.println(processVehicleTraditionalWay(car));
        System.out.println(processVehicleUsingPatternMatching(car));
        processVehicleUsingSwitch(car);

    }

    public static int processVehicleTraditionalWay(Vehicle vehicle){
        if (vehicle instanceof Car) {
            return ((Car) vehicle).getNumberOfSeats();
        } else if (vehicle instanceof Truck) {
            return ((Truck) vehicle).getLoadCapacity();
        } else {
            throw new RuntimeException("Unknown instance of Vehicle");
        }
    }

    public static int processVehicleUsingPatternMatching(Vehicle vehicle){
        if (vehicle instanceof Car car) {
            return car.getNumberOfSeats();
        } else if (vehicle instanceof Truck truck) {
            return truck.getLoadCapacity();
        } else {
            throw new RuntimeException("Unknown instance of Vehicle");
        }
    }

    public static void processVehicleUsingSwitch(Vehicle vehicle){

        switch(vehicle){
            case Car car -> System.out.println("Processing Car...");
            case Truck truck -> System.out.println("Processing Truck...");
        }
    }
}

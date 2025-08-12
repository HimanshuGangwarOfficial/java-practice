package dev.himanshu.multithreading.lock.semaphore;

import java.util.concurrent.Semaphore;

public class ParkingLot {

    private final Semaphore semaphore;

    public ParkingLot(int capacity) {
        semaphore = new Semaphore(capacity);
    }

    public void enter(String carName) {
        try {
            semaphore.acquire();
            System.out.println(carName + " entered the parking lot. Available spaces: " + semaphore.availablePermits());
            Thread.sleep(2000); // Simulate time spent in parking
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            semaphore.release();
            System.out.println(carName + " exited the parking lot. Available spaces: " + semaphore.availablePermits());
        }
    }
}

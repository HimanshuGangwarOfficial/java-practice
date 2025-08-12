package dev.himanshu.multithreading.lock.semaphore;

public class SemaphoreExample {

    public static void main(String[] args) throws InterruptedException {

        ParkingLot parkingLot = new ParkingLot(3);
        for(int i=1;i<=5;i++){
            int finalI = i;
            Thread car = new Thread(()->{
                parkingLot.enter("Car"+ finalI);
            });
            Thread.sleep(1000);
            car.start();
        }

    }
}

package dev.himanshu.multithreading.synchronize;

public class SynchronizedTest {

    public static void main(String[] args) {

        SharedResource resource = new SharedResource();

        Thread thread1 = new Thread(resource::produceWithSync);
        Thread thread2 = new Thread(resource::produceWithSync);
        thread1.start();
        thread2.start();


        SharedResource resource1 = new SharedResource();
        SharedResource resource2 = new SharedResource();

        Thread thread3 = new Thread(resource1::produceWithSyncBlock);
        Thread thread4 = new Thread(resource2::produceWithSyncBlock);
        thread3.start();
        thread4.start();
    }
}

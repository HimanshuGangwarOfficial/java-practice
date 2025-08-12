package dev.himanshu.multithreading.atomic;

public class AtomicTest {
    public static void main(String[] args) throws InterruptedException {

        SharedResource sharedResource = new SharedResource();

        Runnable runnable = ()->{
            for(int i=0;i<100;i++){
                sharedResource.increment();
            }
        };

        Thread thread1 = new Thread(runnable);
        Thread thread2 = new Thread(runnable);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println(sharedResource.getValue());
    }
}

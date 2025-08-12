package dev.himanshu.multithreading.lock.countdownlatch;


import java.util.concurrent.CountDownLatch;

/*
*  CountDownLatch is a synchronization aid that lets one or more threads wait until a set of operations being performed in other threads is completed.
*  It's like saying: "I (the main thread) will wait until N other threads finish their work — only then I’ll proceed."
* */
public class CountDownLatchExample2 {

    public static void main(String[] args) throws InterruptedException {

        CountDownLatch countDownLatch = new CountDownLatch(3);

        for(int i=1;i<=3;i++){
            int finalI = i;
            Thread thread = new Thread(()->{
                System.out.println("Worker "+ finalI +" is doing some work");
                try {
                    Thread.sleep(2000); // Simulate work
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Worker "+ finalI +" finished his work");
                countDownLatch.countDown(); // Decrease latch count
            });
            thread.start();
        }

        countDownLatch.await();
        System.out.println("Main thread can go home now");
    }
}

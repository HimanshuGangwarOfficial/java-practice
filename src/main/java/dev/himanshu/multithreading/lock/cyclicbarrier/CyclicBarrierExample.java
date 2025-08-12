package dev.himanshu.multithreading.lock.cyclicbarrier;


import java.sql.SQLOutput;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

/*
*  A CyclicBarrier is a synchronization aid that allows a group of threads to all wait for each other to reach a common barrier point (a rendezvous point).
*  Once all threads arrive, the barrier is released, and all threads proceed.
*  The key idea: "No one proceeds until everyone arrives."
* */
public class CyclicBarrierExample {

    public static void main(String[] args) {

        CyclicBarrier cyclicBarrier = new CyclicBarrier(3,()->{
            System.out.println("All threads reached the barrier. Proceeding...");
        });

        Thread thread1 = new Thread(()->{
            System.out.println("Thread 1 is working");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Thread 1 reached and waiting at barrier");
            try {
                cyclicBarrier.await();
            } catch (InterruptedException | BrokenBarrierException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Thread 1 proceeding further");
        });

        Thread thread2 = new Thread(()->{
            System.out.println("Thread 2 is working");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Thread 2 reached and waiting at barrier");
            try {
                cyclicBarrier.await();
            } catch (InterruptedException | BrokenBarrierException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Thread 2 proceeding further");
        });

        Thread thread3 = new Thread(()->{
            System.out.println("Thread 3 is working");
            try {
                Thread.sleep(4000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Thread 3 reached and waiting at barrier");
            try {
                cyclicBarrier.await();
            } catch (InterruptedException | BrokenBarrierException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Thread 3 proceeding further");
        });

        thread1.start();
        thread2.start();
        thread3.start();


    }
}

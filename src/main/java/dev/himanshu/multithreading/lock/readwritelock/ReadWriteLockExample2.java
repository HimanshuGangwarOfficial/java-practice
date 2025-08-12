package dev.himanshu.multithreading.lock.readwritelock;

import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockExample2 {

    public static void main(String[] args) throws InterruptedException {

        SharedResource sharedResource = new SharedResource();

        Runnable runnable = ()->{
            for(int i=0;i<1000;i++){
                sharedResource.increment();
            }
        };

        Thread thread1 = new Thread(runnable);
        Thread thread2 = new Thread(runnable);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();
        System.out.println(sharedResource.getCount());
    }

    static class SharedResource{
        private int count = 0;

        ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

        public void increment(){
            lock.writeLock().lock();
            try{
                count++;
            }finally {
                lock.writeLock().unlock();
            }
        }

        public int getCount(){
            lock.readLock().lock();
            try{
                return count;
            }finally {
                lock.readLock().unlock();
            }
        }
    }
}

package dev.himanshu.multithreading.lock.stampedlock;

import java.util.concurrent.locks.StampedLock;

public class StampedLockExample1 {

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

        StampedLock lock = new StampedLock();

        public void increment(){
            long stamped = lock.writeLock();
            try{
                count++;
            }finally {
                lock.unlockWrite(stamped);
            }

        }

        public int getCount(){

            /*
            * tryOptimisticRead() is a non-blocking, optimistic read lock method in StampedLock.
            * It allows a thread to read shared data without acquiring a full read lock, assuming that no write will occur during the read.
            * It’s fast and efficient, but must be validated afterward to ensure data consistency.
            * */
            long stamped = lock.tryOptimisticRead();
            int ans = count;
            // Below Checking if the lock has not been exclusively acquired since issuance of the given stamp
            // If return false do go inside if, directly return the ans
            if(lock.validate(stamped)){
                // fallback to full read lock
                stamped = lock.readLock();
                try{
                    ans = count;
                }finally {
                    lock.unlockRead(stamped);
                }
            }

            return ans;
        }
    }
}


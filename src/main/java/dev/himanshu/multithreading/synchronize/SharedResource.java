package dev.himanshu.multithreading.synchronize;

public class SharedResource {

    public void produceWithSyncBlock()  {
        synchronized (SharedResource.class){
            System.out.println("Lock acquired by : "+ Thread.currentThread().getName());
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Lock released by : "+ Thread.currentThread().getName());
    }

    public synchronized void produceWithSync()  {

        System.out.println("Lock acquired by : "+ Thread.currentThread().getName());
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Lock released by : "+ Thread.currentThread().getName());
    }

}

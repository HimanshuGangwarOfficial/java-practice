package dev.himanshu.multithreading.waitNotify;

public class SharedResource {

    private boolean isAvailable = false;

    public synchronized void addItem(){
        isAvailable = true;
        System.out.println("Item has been added by producer thread");
        notifyAll();
    }

    public synchronized void consumeItem(){
        if(!isAvailable){
            System.out.println("Consumer thread is waiting for item to consume");
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Item is consumed by the consumer thread");
        isAvailable = false;
    }
}

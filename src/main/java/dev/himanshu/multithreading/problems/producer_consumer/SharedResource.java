package dev.himanshu.multithreading.problems.producer_consumer;

import java.util.LinkedList;
import java.util.Queue;

public class SharedResource {

    private Queue<Integer> buffer;
    private int bufferSize;

    public SharedResource(int bufferSize){
        buffer = new LinkedList<>();
        this.bufferSize = bufferSize;
    }

    public synchronized void produce(int item) throws InterruptedException {
        if(buffer.size() == bufferSize){
//            System.out.println("Buffer is full waiting for consumer to consume");
            wait();
        }

        buffer.add(item);
//        System.out.println("Notifying consumer that there is an item added in the buffer");
        notifyAll();
    }

    public synchronized int consumer() throws InterruptedException {
        if(buffer.isEmpty()){
//            System.out.println("Waiting for the producer to add item in the bucket");
            wait();
        }

        int item = buffer.poll();
//        System.out.println("Notifying the producer that buffer has space now");
        notifyAll();

        return item;
    }
}

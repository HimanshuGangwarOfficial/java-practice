package dev.himanshu.multithreading.problems.producer_consumer;

import java.util.ArrayDeque;
import java.util.Queue;

public class ProducerConsumer {
    public static void main(String[] args) {

       SharedResource resource = new SharedResource(10);

        Thread producer = new Thread(()->{

            for(int i =0 ;i<20;i++){
                try {
                    Thread.sleep(1000);
                    System.out.println("Item Produced: "+ i);
                    resource.produce(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread consumer = new Thread(()->{
            for(int i =0 ;i<20;i++){
                try {
                    int item = resource.consumer();
                    System.out.println("Item consumed: "+item);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

        });

        producer.start();
        consumer.start();
    }
}

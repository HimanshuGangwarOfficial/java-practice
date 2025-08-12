package dev.himanshu.multithreading.waitNotify;

public class Test {

    public static void main(String[] args) {

        SharedResource sharedResource = new SharedResource();

        Runnable producerTask = ()->{
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            sharedResource.addItem();
        };

        Runnable consumerTask = sharedResource::consumeItem;

        Thread producer = new Thread(producerTask);
        Thread consumer = new Thread(consumerTask);

        producer.start();
        consumer.start();
    }
}

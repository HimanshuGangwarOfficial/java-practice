package dev.himanshu.multithreading.atomic;

import java.util.concurrent.atomic.AtomicInteger;

public class SharedResource {

    private final AtomicInteger value = new AtomicInteger(0);

    public void increment(){
        value.incrementAndGet();
    }

    public int getValue(){
        return value.get();
    }
}

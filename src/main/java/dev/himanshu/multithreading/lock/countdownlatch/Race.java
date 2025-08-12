package dev.himanshu.multithreading.lock.countdownlatch;

import java.util.concurrent.CountDownLatch;

public class Race {

    private final CountDownLatch startSignal;

    public Race(int numberOfRunners) {
        startSignal = new CountDownLatch(1); // Initialize the latch with count 1
    }

    public void startRace() throws InterruptedException {
        System.out.println("Race official: 'Ready, set, go!'");

        startSignal.countDown(); // Signal that the race has started
    }

    public void waitForStart(String runnerName) throws InterruptedException {
        startSignal.await(); // Wait until the race official says 'go'
        System.out.println(runnerName + " started running.");
    }
}

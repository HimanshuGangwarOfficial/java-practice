package dev.himanshu.multithreading.lock;

public class CountDownLatchExample {

    public static void main(String[] args) throws InterruptedException {

        Race race = new Race(10);

        for(int i=1;i<=10;i++){
            int finalI = i;
            Thread runner = new Thread(()->{
                try {
                    race.waitForStart("Runner"+ finalI);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
            runner.start();
        }

        race.startRace();

    }
}

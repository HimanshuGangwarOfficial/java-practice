package dev.himanshu.multithreading.executors;

import java.util.concurrent.*;

public class CustomThreadPoolExecutor {

    public static void main(String[] args) {

            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(
                    2,
                    4,
                    10,
                    TimeUnit.MINUTES,
                    new ArrayBlockingQueue<>(4),
                    new CustomeThreadFactory(),
                    new CustomerRejectionHandler()
            );

            for(int i=0;i<7;i++){
                int finalI = i;
                threadPoolExecutor.submit(()->{
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("Task"+ finalI +" Executed by: "+ Thread.currentThread().getName());
                });
            }

            threadPoolExecutor.shutdown();
    }
}

class CustomeThreadFactory implements ThreadFactory{
    @Override
    public Thread newThread(Runnable r) {

        //        thread.setName("MyThread");
        return new Thread(r);
    }
}


class CustomerRejectionHandler implements RejectedExecutionHandler{

    @Override
    public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
        System.out.println("Tasj has been rejected: "+ r.toString());
    }
}
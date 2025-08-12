package dev.himanshu.multithreading.executors;

import java.util.ArrayList;
import java.util.List;
import java.util.ListResourceBundle;
import java.util.concurrent.*;

public class FutureTest {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(
                2,
                4,
                10,
                TimeUnit.MINUTES,
                new ArrayBlockingQueue<>(4),
                new CustomeThreadFactory(),
                new CustomerRejectionHandler()
        );


        /*
        *  public     Future<?> submit(Runnable task)
        *  public <T> Future<T> submit(Runnable task, T result)
        *  public <T> Future<T> submit(Callable<T> task)
        * */

        // Case-1
        Future<?> result1 = threadPoolExecutor.submit(() -> System.out.println("Executing the task..."));

        System.out.println(result1.isCancelled());
        System.out.println(result1.isDone());
        Object object = result1.get();
        System.out.println(object == null);


        // Case-2 (Work around of case-3)
        List<Integer> list = new ArrayList<>();
        Future<List<Integer>> result2 = threadPoolExecutor.submit(new MyRunnable(list), list);

        List<Integer> outputList = result2.get();
        System.out.println(outputList);


        //Case -3 (Best way to achieve case-2)
        Future<List<Integer>> result3 = threadPoolExecutor.submit(() -> {
            List<Integer> list1 = new ArrayList<>();
            list1.add(100);
            list1.add(200);
            return list1;
        });
        List<Integer> outputLit1 = result3.get();
        System.out.println(outputLit1);

        threadPoolExecutor.shutdown();
    }
}

class MyRunnable implements Runnable{

    List<Integer> list ;

    MyRunnable(List<Integer> list){
        this.list = list;
    }

    @Override
    public void run() {
        list.add(10);
        list.add(20);
    }
}
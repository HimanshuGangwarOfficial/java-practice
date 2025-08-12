package dev.himanshu.multithreading.executors;

import java.util.concurrent.*;

public class CompletableFutureTest {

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
        *  public static <U> CompletableFuture<U> supplyAsync(Supplier<U> supplier)
        *  public static <U> CompletableFuture<U> supplyAsync(Supplier<U> supplier,Executor executor)
        * */

        CompletableFuture<String> result1 = CompletableFuture.supplyAsync(() -> {
            return "Task Completed!!";
        });
        System.out.println(result1.get());

        CompletableFuture<String> result2 = CompletableFuture.supplyAsync(() -> {
            return "Task Completed!!";
        }, threadPoolExecutor);
        System.out.println(result2.get());


        /*
        *  Note: All stages wait for the previous stage's result — this is the promise chain nature of CompletableFuture.
        *        Each stage waits for the previous stage to complete before it starts — even when it's async.
        * */


        /*
        * public <U> CompletableFuture<U> thenApply(Function<? super T,? extends U> fn)
        * public <U> CompletableFuture<U> thenApplyAsync(Function<? super T,? extends U> fn)
        * public <U> CompletableFuture<U> thenApplyAsync(Function<? super T,? extends U> fn, Executor executor)
        * */

        CompletableFuture<String> result3 = CompletableFuture.supplyAsync(() -> {
            System.out.println("supplyAsync executed by: "+ Thread.currentThread().getName());
            return "Himanshu";
        }, threadPoolExecutor).thenApply((firstname) -> {
            System.out.println("thenApply executed by: "+ Thread.currentThread().getName());
            return firstname + " Gangwar";
        });
        System.out.println(result3.get());

        CompletableFuture<String> result4 = CompletableFuture.supplyAsync(() -> {
            System.out.println("supplyAsync executed by: "+ Thread.currentThread().getName());
            return "Himanshu";
        }, threadPoolExecutor).thenApplyAsync((firstname) -> {
            System.out.println("thenApplyAsync executed by: "+ Thread.currentThread().getName());
            return firstname + " Gangwar";
        }, threadPoolExecutor);

        System.out.println(result4.get());

        threadPoolExecutor.shutdown();


        /*
        *  public <U> CompletableFuture<U> thenCompose(Function<? super T, ? extends CompletionStage<U>> fn)
        *  public <U> CompletableFuture<U> thenComposeAsync(Function<? super T, ? extends CompletionStage<U>> fn)
        *  public <U> CompletableFuture<U> thenComposeAsync(Function<? super T, ? extends CompletionStage<U>> fn,Executor executor)
        * */

        CompletableFuture<String> future = getUserId()
                .thenCompose(CompletableFutureTest::getUserProfile);

        System.out.println("Final result: " + future.get());

        /*
        *  public CompletableFuture<Void> thenAccept(Consumer<? super T> action)
        *  public CompletableFuture<Void> thenAcceptAsync(Consumer<? super T> action)
        *  public CompletableFuture<Void> thenAcceptAsync(Consumer<? super T> action,Executor executor)
        * */


        /*
        *  public <U,V> CompletableFuture<V> thenCombine(CompletionStage<? extends U> other,BiFunction<? super T,? super U,? extends V> fn)
        *  public <U,V> CompletableFuture<V> thenCombineAsync(CompletionStage<? extends U> other,BiFunction<? super T,? super U,? extends V> fn)
        *  public <U,V> CompletableFuture<V> thenCombineAsync(CompletionStage<? extends U> other,BiFunction<? super T,? super U,? extends V> fn, Executor executor)
        * */

        CompletableFuture<Integer> future1 = CompletableFuture.supplyAsync(() -> 10);
        CompletableFuture<Integer> future2 = CompletableFuture.supplyAsync(() -> 20);

        CompletableFuture<Integer> result = future1.thenCombine(future2, (a, b) -> a + b);

        result.thenAccept(sum -> System.out.println("Sum is: " + sum));

        System.out.println("Main Thread completed");


    }


    static CompletableFuture<String> getUserId() {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetching user ID...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "user123";
        });
    }

    static CompletableFuture<String> getUserProfile(String userId) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetching profile for " + userId);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Profile data of " + userId;
        });
    }
}

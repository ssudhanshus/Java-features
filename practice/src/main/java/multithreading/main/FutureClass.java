package multithreading.main;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FutureClass {

    public static void main(String args[]) throws ExecutionException, InterruptedException {

        CompletableFuture<String> helloFuture =
                CompletableFuture.supplyAsync(() -> {
                    for (int i = 0; i < 5; i++) {
                        System.out.println("Hello");
                    }
                    return "Done";
                });
        CompletableFuture<String> greetingFuture
                = CompletableFuture.supplyAsync(() -> "World");

        CompletableFuture<String> combinedFuture
                = helloFuture.thenCombine(
                greetingFuture, (m1, m2) -> m1 + " " + m2);

        System.out.println(combinedFuture.get());

        System.out.println("====================================================");
        System.out.println("2nd Type");
        System.out.println("====================================================");
        CompletableFuture<Void> future =
                CompletableFuture.runAsync(() -> {
                    System.out.println("Async Task");
                });

        future.join();

        System.out.println("====================================================");
        System.out.println("3rd Type");
        System.out.println("====================================================");

        CompletableFuture.supplyAsync(() -> 10)
                .thenApply(x -> x * 2)        // transforms
                .thenAccept(System.out::println) // consumes
                .thenRun(() -> System.out.println("Done"));

        System.out.println("====================================================");
        System.out.println("4th Type");
        System.out.println("====================================================");

        CompletableFuture<Void> all =
                CompletableFuture.allOf(
                        CompletableFuture.runAsync(() -> System.out.println("Task1")),
                        CompletableFuture.runAsync(() -> System.out.println("Task2"))
                );

        all.join();


        System.out.println("====================================================");
        System.out.println("5th Type");
        System.out.println("====================================================");

        ExecutorService executor =
                Executors.newFixedThreadPool(5);


        CompletableFuture<String> futureExecutor =
                CompletableFuture.supplyAsync(() -> "Async", executor);

        System.out.println(futureExecutor.join());
        executor.shutdown();



    }
}

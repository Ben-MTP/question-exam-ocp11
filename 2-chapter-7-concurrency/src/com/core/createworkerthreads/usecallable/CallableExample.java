package com.core.createworkerthreads.usecallable;

import java.util.concurrent.*;

/**
 * @author manhkm
 * @created 6/1/2025
 * @project question-exam
 * @description:
 */
public class CallableExample {
    public static final Integer POOL_SIZE = 100;
    public static final Integer TOTAL_TASK = 2_000_000;

    public static void main(String[] args) {

        try {
            Callable<Integer> task = new MyCallable();
            ExecutorService executor = Executors.newFixedThreadPool(POOL_SIZE);

            // Execute total task:
            for (int i = 0; i < TOTAL_TASK; i++) {
                Future<Integer> future = executor.submit(task);
                System.out.println("Result[" + i + "]: " + future.get());
            }

            executor.shutdown();
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
    }
}

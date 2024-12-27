package com.core.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author manhkm
 * @created 11/28/2024
 * @project java-feature
 * @description:
 */
public class ExecutorServiceMain {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(5);

        int size = 20;
        for (int i = 0; i < size; i++) {
            Runnable runnable = new MyRunnable("runnable-" + i);
            executorService.execute(runnable);
        }

        executorService.shutdown();
    }
}

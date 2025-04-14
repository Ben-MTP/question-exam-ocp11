package com.core;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author manhkm
 * @created 14/4/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q41ExecutorServiceEx {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.submit(() -> {
            System.out.println("Task is running...");
        });

        // shutdown:
        executor.shutdown();
    }
}

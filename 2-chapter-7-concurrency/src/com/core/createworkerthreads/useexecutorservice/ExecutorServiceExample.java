package com.core.createworkerthreads.useexecutorservice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author manhkm
 * @created 6/1/2025
 * @project question-exam
 * @description:
 */
public class ExecutorServiceExample {
    public static void main(String[] args) {
        // B1: Create ThreadPool:
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // B2: Init Runnable:
        Runnable task1 = () -> {
            System.out.println("Task 1 executed by: " + Thread.currentThread().getName());
        };

        Runnable task2 = () -> {
            System.out.println("Task 2 executed by: " + Thread.currentThread().getName());
        };

        // B3: Add Runnable into ThreadPool:

        executor.submit(task1);
        executor.submit(task2);

        // B4: shutdown service:
        executor.shutdown();
    }
}

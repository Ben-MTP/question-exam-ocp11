package com.core;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class Q30ThreadPoolWithRunnableCallable {
    public static void main(String[] args) {
        Runnable r = () -> System.out.println(Thread.currentThread() + "\t-In Runnable...");

        Callable<Integer> c = () -> {
            System.out.println(Thread.currentThread() + "\t-In Callable...");
            return 0;
        };

        // Init Thread Pool:
        var es = Executors.newCachedThreadPool();

        try {
            Future<Integer> fi1 = es.submit(c);
            System.out.println(Thread.currentThread() + "\t- value of Callable: " + fi1.get());
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        es.submit(r);
        es.submit(r);
        es.submit(r);
        es.submit(r);
        es.submit(r);
        es.submit(r);
        es.submit(r);
        es.submit(r);
        es.submit(r);
        es.submit(r);
        es.submit(r);

        // es.execute(c);   // Need cast into Runnable
        // es.execute(r);

        // Shutdown Thread Pool:
        es.shutdown();
    }
}

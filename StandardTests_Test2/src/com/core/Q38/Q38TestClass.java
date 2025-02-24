package com.core.Q38;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author manhkm
 * @created 24/2/2025
 * @project question-exam
 * @description:
 */
public class Q38TestClass {
    public static void main(String[] args) throws Exception {
        var es = Executors.newSingleThreadExecutor();
        var future = es.submit(new MyCallable());
        System.out.println(future.get());

        es.shutdown();
    }
}

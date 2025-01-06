package com.core.createworkerthreads.usecallable;

import java.time.LocalDateTime;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadLocalRandom;

/**
 * @author manhkm
 * @created 6/1/2025
 * @project question-exam
 * @description:
 */
public class MyCallable implements Callable<Integer> {
    @Override
    public Integer call() throws Exception {
        Integer response = executeService();
        return response;
    }

    private Integer executeService() {
        // TODO: Call service external:
        try {
            Thread.sleep(2);
            int min = 1;
            int max = 100;
            Integer result = ThreadLocalRandom.current().nextInt(min, max);
            System.out.println(Thread.currentThread().getName() + "-calling method external... result: " + result + ", at: " + LocalDateTime.now());
            return result;
        } catch (InterruptedException e) {
            throw new RuntimeException("Exception when execute method calling external service...");
        }
    }
}

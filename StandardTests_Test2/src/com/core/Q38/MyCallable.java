package com.core.Q38;

import java.util.concurrent.Callable;

/**
 * @author manhkm
 * @created 24/2/2025
 * @project question-exam
 * @description:
 */
public class MyCallable implements Callable<String> {
    @Override
    public String call() throws Exception {
//        Thread.sleep(50_000);
        Thread.sleep(50);
        return "DONE";
    }
}

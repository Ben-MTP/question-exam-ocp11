package com.core.concurrency;

/**
 * @author manhkm
 * @created 11/28/2024
 * @project java-feature
 * @description:
 */
public class ThreadMain {
    public static void main(String[] args) {
        int size = 1_000_000;
        for (int i = 0; i < size; i++) {
            Thread thread = new MyThread("thread-" + i);
            thread.start();
        }
    }
}

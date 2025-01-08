package com.core.threadsafe.usesynchronized;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author manhkm
 * @created 6/1/2025
 * @project question-exam
 * @description:
 *
 * AtomicXXX là một kiểu Object, thế nên việc khởi tạo nó giống với việc khởi tạo Object trong Java
 * Thông qua keywork new Object...
 */
public class AtomicExample {

    private AtomicInteger count = new AtomicInteger();

    public void increment() {
        count.incrementAndGet();
    }

    public static void main(String[] args) {
        System.out.println("AtomicExample started...");
        AtomicExample example = new AtomicExample();
        List<Thread> groupThread = new ArrayList<>();

        int totalThread = 1000;
        for (int i = 0; i < totalThread; i++) {
            Thread t1 = new Thread(() -> {
                for (int j = 0; j < 1_000; j++) {
                    example.increment();
                }
            });

            t1.start();
            groupThread.add(t1);
        }

        // Waiting groupThread:
        for (Thread i : groupThread) {
            try {
                i.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Final counter: " + example.count);
    }
}

package com.core.threadsafe.usesynchronized;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

/**
 * @author manhkm
 * @created 6/1/2025
 * @project question-exam
 * @description:
 */
public class SemaphoreExample {

    Semaphore ticket = new Semaphore(1);

    private int count = 0;

    public void increment() {
        try {
            ticket.acquire();
            count++;
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            ticket.release();
        }
    }

    public static void main(String[] args) {
        System.out.println("SemaphoreExample started...");
        SemaphoreExample example = new SemaphoreExample();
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

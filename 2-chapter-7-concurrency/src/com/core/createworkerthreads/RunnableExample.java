package com.core.createworkerthreads;

import java.time.LocalDateTime;

/**
 * @author manhkm
 * @created 6/1/2025
 * @project question-exam
 * @description: Example Using Runnable:
 */
public class RunnableExample {
    public static void main(String[] args) {
        Runnable myRunnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Begin execute...");
                while (true) {
                    try {
                        System.out.println("Execute method run() of MyRunnable..." + LocalDateTime.now());
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };

        Thread myThread = new Thread(myRunnable);
        myThread.start();
    }
}

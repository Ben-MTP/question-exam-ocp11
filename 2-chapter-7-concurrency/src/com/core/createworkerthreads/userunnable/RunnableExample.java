package com.core.createworkerthreads.userunnable;

import java.time.LocalDateTime;

/**
 * @author manhkm
 * @created 6/1/2025
 * @project question-exam
 * @description: Example Using Runnable:
 */
public class RunnableExample {
    public static void main(String[] args) {

        // B1: Khởi tạo Runnable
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

        // B2: Khởi tạo thread từ Runnable đó:
        Thread myThread = new Thread(myRunnable);

        // B3: Start thread:
        myThread.start();
    }
}

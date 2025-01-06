package com.core.createworkerthreads.usethread;

import java.time.LocalDateTime;

/**
 * @author manhkm
 * @created 6/1/2025
 * @project question-exam
 * @description:
 */
public class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Start...");
        while (true) {
            try {
                System.out.println("Execute method run() of MyThread..." + LocalDateTime.now());
                Thread.sleep(1_000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

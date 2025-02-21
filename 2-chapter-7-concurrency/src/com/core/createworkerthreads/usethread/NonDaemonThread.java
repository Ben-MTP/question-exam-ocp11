package com.core.createworkerthreads.usethread;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class NonDaemonThread extends Thread {
    @Override
    public void run() {
        System.out.println(Thread.currentThread() + " (Non-Daemon) is starting...");
        try {
            Thread.sleep(2_000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread() + " (Non-Daemon) is finished.");
    }
}

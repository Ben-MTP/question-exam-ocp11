package com.core.createworkerthreads.usethread;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class MyThread2 extends Thread {
    @Override
    public void run() {
        System.out.println(Thread.currentThread() + " is daemon: " + isDaemon());
    }
}

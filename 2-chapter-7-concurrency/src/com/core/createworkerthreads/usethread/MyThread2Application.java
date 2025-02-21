package com.core.createworkerthreads.usethread;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class MyThread2Application {
    public static void main(String[] args) {

        // Create a daemon thread:
        MyThread2 thread1 = new MyThread2();
        thread1.setDaemon(true);
        thread1.start();

        // Create a non-daemon thread:
        MyThread2 thread2 = new MyThread2();
        thread2.setDaemon(false);
        thread2.start();

        try {
            thread1.join();
            thread2.join();
            System.out.println("Thread main stopped...");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

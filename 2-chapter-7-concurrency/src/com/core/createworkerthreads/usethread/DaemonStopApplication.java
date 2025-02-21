package com.core.createworkerthreads.usethread;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class DaemonStopApplication {
    public static void main(String[] args) {
        DaemonThread daemonThread = new DaemonThread();
        daemonThread.setDaemon(true);
        daemonThread.start();

        NonDaemonThread nonDaemonThread = new NonDaemonThread();
        nonDaemonThread.setDaemon(false);
        nonDaemonThread.start();

        // Cho join cùng vòng đời của Main Thread:
        try {
            nonDaemonThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Main thread is finished...");
    }
}

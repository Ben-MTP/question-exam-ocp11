package com.core.pollingwithsleep;

/**
 * @author manhkm
 * @created 8/1/2025
 * @project question-exam
 * @description:
 */
public class CheckResultExample {
    private static int counter = 0;

    public static void main(String[] args) {
        new Thread(() -> {
            for (int i = 0; i < 500; i++) {
                CheckResultExample.counter++;
            }
        }).start();

        while (CheckResultExample.counter < 100) {
            System.out.println("Not reached yet");
            try {
                Thread.sleep(1_000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Reached!!!");
    }

}

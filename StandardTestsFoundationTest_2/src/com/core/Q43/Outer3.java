package com.core.Q43;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description:
 */
public class Outer3 {
    static void createAnonymous() {
        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println(Thread.currentThread().getName() + "-Inside static anonymous class");
            }
        };

        new Thread(r).start();
    }
}

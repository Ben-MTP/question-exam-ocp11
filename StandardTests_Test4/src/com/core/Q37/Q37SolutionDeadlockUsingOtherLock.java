package com.core.Q37;

/**
 * @author manhkm
 * @created 25/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q37SolutionDeadlockUsingOtherLock {
    static StringBuilder sb1 = new StringBuilder();
    static StringBuilder sb2 = new StringBuilder();
    static final Object lock = new Object();    // Đối tượng khóa chung khác

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            synchronized (lock) {
                sb1.append("X");
                sb2.append("Y");
                System.out.println(sb1);
            }
        });

        thread1.start();

        Thread thread2 = new Thread(() -> {
            synchronized (lock) {
                sb2.append("Y");
                sb1.append("X");
                System.out.println(sb2);
            }
        });

        thread2.start();

    }
}

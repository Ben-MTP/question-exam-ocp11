package com.core.Q37;

/**
 * @author manhkm
 * @created 25/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q37NormalDeadlock {
    static StringBuffer sb1 = new StringBuffer();   // Chỉ nhập X
    static StringBuffer sb2 = new StringBuffer();   // Chỉ nhập Y

    public static void main(String[] args) {
        // Thread 1: khóa sb1 -> append sb1, khóa sb2 -> append sb2 -> in ra sb1:
        // Thread 2: khóa sb2 -> append sb2, khóa sb1 -> append sb1 -> in ra sb2:

        Thread thread1 = new Thread(() -> {
            synchronized (sb1) {
                sb1.append("X");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                synchronized (sb2) {
                    sb2.append("Y");
                }
            }
            System.out.println(sb1);
        });
        thread1.start();

        Thread thread2 = new Thread(() -> {
            synchronized (sb2) {
                sb2.append("Y");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                synchronized (sb1) {
                    sb1.append("X");
                }
            }
            System.out.println(sb2);
        });
        thread2.start();

    }

}

package com.core.Q37;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * @author manhkm
 * @created 25/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q37SolutionDeadlockReentrantLock {
    static StringBuffer sb1 = new StringBuffer();
    static StringBuffer sb2 = new StringBuffer();
    static Lock lock1 = new ReentrantLock();
    static Lock lock2 = new ReentrantLock();

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            try {
                if(lock1.tryLock(1, TimeUnit.SECONDS)) {
                    sb1.append("X");
                    if(lock2.tryLock(1, TimeUnit.SECONDS)) {
                        sb2.append("Y");
                        lock2.unlock();
                    }
                    lock1.unlock();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println(sb1);
        });

        thread1.start();

        Thread thread2 = new Thread(() -> {
            try {
                if(lock2.tryLock(1, TimeUnit.SECONDS)) {
                    sb2.append("Y");
                    if(lock1.tryLock(1, TimeUnit.SECONDS)) {
                        sb1.append("X");
                        lock1.unlock();
                    }
                    lock2.unlock();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println(sb2);
        });

        thread2.start();
    }
}

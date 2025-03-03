package com.core.Q27;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * @author manhkm
 * @created 6/2/2025
 * @project question-exam
 * @description:
 */
public class Q27SynchronizedCollectionExample {
    public static void main(String[] args) {
        Set<Integer> set = Collections.synchronizedSet(new HashSet<>());

        // Sử dụng trong multi-threading:
        Runnable task = () -> {
            for (int i = 0; i < 5; i++) {
                set.add(i);
                System.out.println(Thread.currentThread().getName() + " added " + i);
            }
        };

        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);

        thread1.start();
        thread2.start();
    }
}

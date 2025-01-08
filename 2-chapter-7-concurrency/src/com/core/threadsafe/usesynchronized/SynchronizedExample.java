package com.core.threadsafe.usesynchronized;

import java.util.ArrayList;
import java.util.List;

/**
 * @author manhkm
 * @created 6/1/2025
 * @project question-exam
 * @description: Trong trường hợp sử dụng có 2 Thread, có thể chưa thể hiện được hết sự ảnh hưởng của nó trong việc sai lệch dữ liệu.
 */
public class SynchronizedExample {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public static void main(String[] args) {
        System.out.println("SynchronizedExample started...");
        SynchronizedExample example = new SynchronizedExample();
        List<Thread> groupThread = new ArrayList<>();

        int totalThread = 1000;
        for (int i = 0; i < totalThread; i++) {
            Thread t1 = new Thread(() -> {
                for (int j = 0; j < 1_000; j++) {
                    example.increment();
                }
            });

            t1.start();
            groupThread.add(t1);
        }

        // Waiting groupThread:
        for (Thread i : groupThread) {
            try {
                i.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Final counter: " + example.count);
    }
}

package com.core.concurrency.synch;

/**
 * @author manhkm
 * @created 11/28/2024
 * @project java-feature
 * @description:
 */
public class MyThreadCounterReentranceLockMain {
    public static void main(String[] args) {

        long startTime = System.currentTimeMillis();

        CounterReentranceLock counter = new CounterReentranceLock();
        int size = 1_000_000;

        // Thread 1 tăng counter size lần:
        Thread thread1 = new Thread(() -> {
           for(int i = 0; i < size; i++){
               counter.increment();
           }
        });

        // Thread 2 tăng counter size lần:
        Thread thread2 = new Thread(() -> {
            for(int i = 0; i < size; i++){
                counter.increment();
            }
        });

        // Thread 3 tăng counter size lần:
        Thread thread3 = new Thread(() -> {
            for(int i = 0; i < size; i++){
                counter.increment();
            }
        });

        thread1.start();
        thread2.start();
        thread3.start();

        // Đợi cho 3 thread hoàn thành rồi check kiết quả:
        try {
            thread1.join();
            thread2.join();
            thread3.join();

            System.out.println(counter.getCount() + " in: " + (System.currentTimeMillis() - startTime) + " millis");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


    }
}

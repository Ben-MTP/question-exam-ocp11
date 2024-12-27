package com.core.concurrency.synch;

/**
 * @author manhkm
 * @created 11/28/2024
 * @project java-feature
 * @description:
 */
public class MyThreadCounterMain {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

        CounterReentranceLock counter = new CounterReentranceLock();

        int size = 1_000_000;

        Thread thread = new Thread(() -> {
           for(int i = 0; i < size; i++){
               counter.increment();
           }
        });

        Thread thread2 = new Thread(() -> {
           for(int i = 0; i < size; i++){
               counter.increment();
           }
        });

        Thread thread3 = new Thread(() -> {
            for(int i = 0; i < size; i++){
                counter.increment();
            }
        });

        thread.start();
        thread2.start();
        thread3.start();

        try {
            thread.join();
            thread2.join();
            thread3.join();

            // Chờ tất cả luồng hoàn thành và trả về kết quả:
            System.out.println(counter.getCount() + " in: " + (System.currentTimeMillis() - startTime) + " millis");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}

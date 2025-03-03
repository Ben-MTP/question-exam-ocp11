package com.core.Q36.volatiledemo;

import java.time.LocalDateTime;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class Q36VolatileExample {
    public static void main(String[] args) {

        // Init share data:
        ShareData data = new ShareData();

        // Tạo Thread chạy vô hạn nếu không có volatile:
        Thread t1 = new Thread(() -> {
            System.out.println(Thread.currentThread().getName() + "-Execute method start() of Thread");
            while (data.running) {
                System.out.println(System.currentTimeMillis() + "-Running something...");
            }
            System.out.println("Thread stopped!");
        });

        // Start thread:
        t1.start();

        // Dừng thread sau 2 giây:
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Thread main cập nhật giá trị của data.running về false;
        data.running = false;
        System.out.println("Main thread update running = false");
    }
}

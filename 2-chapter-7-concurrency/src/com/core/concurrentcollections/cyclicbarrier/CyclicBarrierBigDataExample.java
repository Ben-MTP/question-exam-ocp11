package com.core.concurrentcollections.cyclicbarrier;

import java.util.Map;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

/**
 * @author manhkm
 * @created 13/1/2025
 * @project question-exam
 * @description: Bài toán xử lý dữ liệu lớn được chia thành 3 luồng.
 * Mỗi luồng xử lý một phần dữ liệu và cần đồng bộ hóa để hợp nhất kết quả sau mỗi vòng lặp.
 */
public class CyclicBarrierBigDataExample {

    public static void main(String[] args) {

        int numberOfThread = 3;

        // Tạo một CyclicBarrier với số lượng luồng và hành động khi tất cả hoàn thành:
        CyclicBarrier barrier = new CyclicBarrier(numberOfThread, () -> {
            System.out.println("All threads have reached the barrier. Merging result...");
        });

        // Tạo các luồng xử lý dữ liệu:
        for (int i = 0; i < numberOfThread; i++) {
            final int threadId = i + 1;
            new Thread(() -> {
                try {
                    System.out.println("Thread " + threadId + " is processing data...");

                    // Giả lập thời gian xử lý của mỗi thread là khác nhau:
                    Thread.sleep(1000 + (long) (Math.random() * 1_000));
                    System.out.println("Thread " + threadId + " has finished processing data");

                    // Chờ tại Barrier để hợp nhất kết quả:
                    barrier.await();

                    // In ra kết quả sau khi đợi đủ số thành viên:
                    System.out.println("Thread " + threadId + " is moving to the next step.");

                } catch (InterruptedException | BrokenBarrierException e) {
                    e.printStackTrace();
                }
            }).start();
        }

    }
}

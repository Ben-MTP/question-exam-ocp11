package com.core.concurrentcollections.cyclicbarrier;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

/**
 * @author manhkm
 * @created 6/1/2025
 * @project question-exam
 * @description:
 *
 * Chưa rõ các tình huống thực tế khi áp dụng kiểu CyclicBarrier này khi nào?
 * Chỉ biết rằng, nó đợi cho đủ số lượng các Runnable đứng trước barrier đủ, rồi mới bắt đầu chạy.
 */
public class CyclicBarrierExample {
    public static void main(String[] args) {
        CyclicBarrier barrier = new CyclicBarrier(4, () -> {
            System.out.println("All parties are at the barrier...");
        });

        Runnable task = () -> {
            try {
                System.out.println(Thread.currentThread().getName() + " is waiting");
                barrier.await();
                System.out.println(Thread.currentThread().getName() + " has crossed the barrier");
            } catch (InterruptedException | BrokenBarrierException e) {
                e.printStackTrace();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);

        t1.start();
        t2.start();
        t3.start();
    }
}

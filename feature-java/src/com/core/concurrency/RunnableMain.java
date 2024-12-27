package com.core.concurrency;

/**
 * @author manhkm
 * @created 11/28/2024
 * @project java-feature
 * @description:
 */
public class RunnableMain {
    public static void main(String[] args) {
        int size = 10;
        for (int i = 0; i < size; i++) {
            /**
             * Kết hợp sử dụng cả Thread và Runnable
             * Nhưng tổng số Thread sinh ra từ chương trình đang tăng lên dần.
             */
            Thread thread = new Thread(new MyRunnable("runnable-" + i));
            thread.start();

            Thread thread1 = new MyThread("thread-" + i);
            thread1.start();
        }
    }
}

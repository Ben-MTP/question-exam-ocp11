package com.core.createworkerthreads.usethread;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 * Phân tích một luồng chính của chương trình khi đang chạy.
 *
 * -----
 * Phân tích một cấu hình runtime của Thread:
 * Thread[main,5,main] ~ [1][2][3] trong đó:
 * [1] - Tên của luồng
 * [2] - Quyền ưu tiên được đặt bởi JVM
 * [3] - Nhóm luồng mà nó phụ thuộc vào
 */
public class ApplicationThreadExample {

    public static void main(String[] args) {
        Thread thread = Thread.currentThread();
        System.out.println("The current Thread is: " + thread);
        thread.setName("Manhkm-thread");
        System.out.println("The thread is now named: " + thread);
    }
}

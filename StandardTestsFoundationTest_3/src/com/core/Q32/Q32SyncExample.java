package com.core.Q32;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class Q32SyncExample {
    private final Object lock = new Object();

    /**
     * Không thể đồng bộ hóa trên kiểu dữ liệu nguyên thủy:
     * int, char, double
     */
    void syncMethod() {
        synchronized (lock) {
            System.out.println("Inside synchronized block...");
        }
    }
}

package com.core.threadsafe;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author manhkm
 * @created 9/1/2025
 * @project question-exam
 * @description: Cách xử lý Thread Safe:
 * + sử dụng synchronized
 * + sử dụng Lock Framework
 * + sử dụng Atomic Variable
 * + Cyclic Barriers
 */
public class SheepManagerEx {
    private static final int TOTAL_SHEEP = 20_000_000;
    private static final int CORE_POOL_SIZE = 2000;
    private int sheepCount = 0;

    private synchronized void incrementAndReport() {
        System.out.print((++sheepCount) + " ");
    }

    public static void main(String[] args) {
        // B1: Khởi tạo ThreadPool:
        ExecutorService service = null;
        try {
            service = Executors.newFixedThreadPool(CORE_POOL_SIZE);

            // Khởi tạo biến dùng chung cho chương trình:
            SheepManagerEx manager = new SheepManagerEx();

            // B2: Thực hiện Task
            for (int i = 0; i < TOTAL_SHEEP; i++) {
                service.submit(() -> {
                    manager.incrementAndReport();
                });
            }
        } finally {
            // B3: Shutdown Pool:
            if (service != null) {
                service.shutdown();
            }
        }
    }
}

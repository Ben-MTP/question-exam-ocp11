package com.core.Q20;

/**
 * @author manhkm
 * @created 14/2/2025
 * @project question-exam
 * @description:
 *
 * Bài toán: có 2 Thread: write, read
 * Làm thế nào để khi Threaed write thực hiện xong, thì mới thực hiện thread read.
 *
 */
public class Q20Application {
    public static void main(String[] args) {
        ReadWriteList<Integer> sharedList = new ReadWriteList<>();

        // Thread ghi dữ liệu:
        Thread writer = new Thread(() -> {
            for (int i = 5; i < 10; i++) {
                sharedList.add(i);
                System.out.println("Writer added: " + i + ", current data: " + sharedList.printData());
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });


        // Thread đọc dữ liệu:
        Thread reader = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
//                System.out.println("Data[" + i + "]=" + sharedList.get(i));   // Khi thread chạy đa luồng, thì lúc lấy ra tại index, thì có thể nó chưa được insert vào.
//                System.out.println("Reader read: " + sharedList.size());
                System.out.println("Current data: " + sharedList.printData());
            }
            try {
                Thread.sleep(5_000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // Start thread:
        writer.start();
        try {
            writer.join();

            reader.start();
            reader.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Thread main stop...");

    }
}

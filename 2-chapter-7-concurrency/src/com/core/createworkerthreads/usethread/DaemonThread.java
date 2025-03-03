package com.core.createworkerthreads.usethread;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 *
 * Giả lập bài toán luôn Daemon thread chạy liên tục và không dùng lại.
 * Khi toàn bộ các non-daemon thread kết thúc --> thì liệu rằng daemon thread này có tự động stop hay không?
 * Đối với bài toán của Spring Boot -> sử dụng Tomcat --> thì luôn luôn nó tồn tại một Thread Main chạy.
 */
public class DaemonThread extends Thread {

    @Override
    public void run() {
        while (true) {
            System.out.println(Thread.currentThread() + " (Daemon) is running...");
            try {
                // Giả lập nghiệp vụ thực hiện tốn N thời gian.
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

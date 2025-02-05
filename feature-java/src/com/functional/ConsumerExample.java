package com.functional;

import java.util.function.Consumer;

/**
 * @author manhkm
 * @created 5/2/2025
 * @project question-exam
 * @description:
 * Cách nhớ: Consumer = tiêu thụ, nghĩa là xử lý dữ liệu nhưng không trả về giá trị
 *
 * In ra một tin nhắn ra màn hình:
 */
public class ConsumerExample {
    public static void main(String[] args) {
        Consumer<String> printMessage = message -> {
            System.out.println("Message: " + message);
        };

        printMessage.accept("Khong Minh Manh");
    }
}

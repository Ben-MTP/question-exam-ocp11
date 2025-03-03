package com.core.Q31;

import java.util.List;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class Q31UnsupportedOperationExample {
    public static void main(String[] args) {

        // Khởi tạo danh sách không thể thay đổi:
        List<String> list = List.of("A", "B", "C", "D");

        list.add("E");
    }
}

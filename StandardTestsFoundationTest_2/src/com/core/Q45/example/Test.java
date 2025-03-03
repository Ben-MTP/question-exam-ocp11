package com.core.Q45.example;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description:
 */
public class Test {
    public static void main(String[] args) {
        MyClass obj = new MyClass();

        // Đọc giá trị của MyClass + cùng package:
        System.out.println("Value: " + obj.value);

        // Chỉnh sửa giá trị của MyClass:
        obj.value = 20;
        System.out.println("New value: " + obj.value);
    }
}

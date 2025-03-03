package com.core.Q43;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description: Non-static Inner class (Inner class) là một lớp không khai báo static nằm trong một lớp khác.
 */
public class Outer {
    class Inner {
        // Không hợp lệ: Inner class không thể có static members:
        // static int count = 0;

        // Hợp lệ: static final constant
        static final int MAX = 100;

        // Khai báo thuộc tính kiểu final
        final int num = 10;
    }
}

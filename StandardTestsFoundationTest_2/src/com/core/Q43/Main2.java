package com.core.Q43;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description:
 */
public class Main2 {
    public static void main(String[] args) {
        // Tạo instance của static nested class mà không cần instance của Outer:
        Outer2.Nested2 object = new Outer2.Nested2();
        object.display();
    }
}

package com.core;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class Q12SnippetsAppearingInMethod {
    public static void main(String[] args) {
        method1();
    }

    private static void method1() {
        // var a = b = c = 100;     // Chưa khai báo biến b, c mà đã gán rồi.
//        int a, b, c = 100;
//        System.out.println(a + " - " + b + " - " + c);

//        int a = 100, b, c;
        int a, b, c;
        a = b = c = 100;
    }
}

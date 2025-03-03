package com.core.Q49;

/**
 * @author manhkm
 * @created 13/2/2025
 * @project question-exam
 * @description:
 */
public class Q49TernaryOperatorExample {
    public static void main(String[] args) {
        /**
         * TODO: Chỉ thực hiện 1 trong 2
         * Nếu điều kiện đúng -> thực hiện check1
         * Nếu điều kiện sai -> thực hiện check2
         */
        int value = (false) ? check1() : check2();
        System.out.println("Result: " + value);
    }

    private static int check2() {
        System.out.println("Execute method check2...");
        return 2;
    }

    private static int check1() {
        System.out.println("Execute method check1...");
        return 1;
    }
}

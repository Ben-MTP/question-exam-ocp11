package com.core.Q49;

/**
 * @author manhkm
 * @created 13/2/2025
 * @project question-exam
 * @description:
 */
public class Q49BitwiseORExample {
    public static void main(String[] args) {
        boolean result = true | check();
        System.out.println("Result: " + result);
    }

    private static boolean check() {
        System.out.println("Execute method check...");
        return false;
    }
}

package com.core.Q49;

/**
 * @author manhkm
 * @created 13/2/2025
 * @project question-exam
 * @description:
 */
public class Q49ANDExample {
    public static void main(String[] args) {

        boolean result = false && check();
        System.out.println("Result of main: " + result);
    }

    private static boolean check() {
        System.out.println("Execute method check()");
        return false;
    }
}

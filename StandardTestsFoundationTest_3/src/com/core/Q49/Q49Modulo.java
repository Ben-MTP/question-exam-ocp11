package com.core.Q49;

/**
 * @author manhkm
 * @created 13/2/2025
 * @project question-exam
 * @description:
 */
public class Q49Modulo {
    public static void main(String[] args) {
        int value = initData() % check();
        System.out.println("Result: " + value);
    }

    private static int initData() {
        System.out.println("Execute method initData...");
        return 30;
    }

    private static int check() {
        System.out.println("Execute method check()...");
        return 4;
    }
}

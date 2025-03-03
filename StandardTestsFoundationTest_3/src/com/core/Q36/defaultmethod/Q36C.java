package com.core.Q36.defaultmethod;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class Q36C implements Q36A, Q36B {
    @Override
    public void show() {
        Q36B.super.show();
        Q36A.super.show();

        System.out.println("Execute method show of Q36Instance...");
    }
}

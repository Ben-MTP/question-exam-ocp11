package com.core.Q22;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class Q22SubClass extends Q22BaseClass {
    public void print(String s) {
        System.out.println("SubClass: " + s);
        // Line 1:
        super.print(s);
    }

    public static void main(String[] args) {
        Q22SubClass sc = new Q22SubClass();
        sc.print("location...");
    }
}

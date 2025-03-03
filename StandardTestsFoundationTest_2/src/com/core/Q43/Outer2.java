package com.core.Q43;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description:
 */
public class Outer2 {

    public Outer2() {
        System.out.println("Init default constructor of Outer2...");
    }

    static class Nested2 {
        void display() {
            System.out.println("Calling method display of Nested2 class...");
        }
    }
}

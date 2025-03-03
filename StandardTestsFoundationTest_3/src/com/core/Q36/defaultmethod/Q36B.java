package com.core.Q36.defaultmethod;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
interface Q36B extends Q36Supper {
    default void show() {
        System.out.println("B's method");
    }
}

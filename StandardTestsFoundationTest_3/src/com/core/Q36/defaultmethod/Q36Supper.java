package com.core.Q36.defaultmethod;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public interface Q36Supper {
    default void show() {
        System.out.println("Execute method show of Q36Supper...");
    }
}

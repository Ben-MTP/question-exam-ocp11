package com.core;

/**
 * @author manhkm
 * @created 10/21/2024
 * @project question-exam
 * @description:
 */
public interface BaseInterface {
    default void run(int numberWheel) {
        System.out.println("Running with " + numberWheel + " wheel!");
    }

    static boolean isValid(boolean valid) {
        System.out.println("Vehicle is valid: " + valid);
        return valid;
    }
}

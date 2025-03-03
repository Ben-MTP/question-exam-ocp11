package com.core.Q36;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 *
 * Các field trong Interface luôn phải là public static final.
 * Không thể có transient, volatile, synchronized...
 */
public interface Q36MyInterface {

    // Declare transient variable:
    // transient int x = 10;

    // Declare volatile:
    // volatile int y = 20;


    // 1. Static method:
    static void staticMethod() {
        System.out.println("Static method in interface...");
    }

    // 2. Abstract method:
    void abstractMethod();

    // 3. Default method:
    default void defaultMethod() {
        System.out.println("Default method...");
    }
}

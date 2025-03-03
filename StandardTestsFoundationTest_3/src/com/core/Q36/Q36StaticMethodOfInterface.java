package com.core.Q36;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class Q36StaticMethodOfInterface {
    public static void main(String[] args) {
        // Call static method of interface:
        Q36MyInterface.staticMethod();

        // Call default method -> using instance

        Q36MyInterface instance = new Q36MyInterface() {
            @Override
            public void abstractMethod() {
                System.out.println("Declare method abstract of Interface...");
            }
        };

        // Call abstract method:
        instance.abstractMethod();

        // Call default method:
        instance.defaultMethod();

    }
}

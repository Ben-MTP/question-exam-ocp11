package com.core.Q40;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description:
 */
public class AnonymousClassExample {
    public static void main(String[] args) {
        // Instance of interface: SimpleInterface:
        SimpleInterface obj = new SimpleInterface() {

            // 1. Định nghĩa nội dung của phương thức display.
            @Override
            public void display() {
                System.out.println("Anonymous class implementing SimpleInterface...");
            }
        };

        // 2. Gọi phương thức của Interface
        obj.display();

    }
}

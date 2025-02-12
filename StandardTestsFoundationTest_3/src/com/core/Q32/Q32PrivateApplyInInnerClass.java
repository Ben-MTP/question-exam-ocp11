package com.core.Q32;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class Q32PrivateApplyInInnerClass {

    class Outer {

        private class Inner {
            void show() {
                System.out.println("Hello from Inner class.");
            }
        }

        void display() {
            Inner obj = new Inner();
            obj.show();
        }
    }

    public static void main(String[] args) {
        // TODO: Coding something here!!

    }
}

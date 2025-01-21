package com.core.Q52;

/**
 * @author manhkm
 * @created 21/1/2025
 * @project question-exam
 * @description: Anonymous inner class triển khai một Interface:
 */
public class InterfaceTest {
    public static void main(String[] args) {
        // Anonymous inner class triển khai từ MyInterface:
        MyInterface obj = new MyInterface() {
            @Override
            public void show() {
                System.out.println("Anonymous inner class implementing an interface...");
            }
        };

        obj.show();
    }
}

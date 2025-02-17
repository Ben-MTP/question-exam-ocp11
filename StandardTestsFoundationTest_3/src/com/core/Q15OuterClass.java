package com.core;

/**
 * @author manhkm
 * @created 14/2/2025
 * @project question-exam
 * @description:
 */
public class Q15OuterClass {

    static int staticVar = 100;

    int instanceVar = 200;

    public static void staticMethod() {
        int localVar = 300;
        final int finalLocalVar = 400;
        int effectivelyFinalVar = 500;

        class InnerClass {
            public void display() {
                // Truy cập biến static của lớp bao:
                System.out.println("staticVar: " + staticVar);
            }
        }

        // Tạo instance của inner class:
        InnerClass inner = new InnerClass();

        // Thực hiện hàm display() của Inner class:
        inner.display();
    }

    public static void main(String[] args) {
        Q15OuterClass.staticMethod();
    }
}

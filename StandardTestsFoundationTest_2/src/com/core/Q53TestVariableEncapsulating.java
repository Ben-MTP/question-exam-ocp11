package com.core;

/**
 * @author manhkm
 * @created 21/1/2025
 * @project question-exam
 * @description:
 */
public class Q53TestVariableEncapsulating {
    static int si = 10;
    int ii = 20;

    public void inner() {
        // automatic variable:
        int ai = 30;
//        ai = 31;

        // automatic final variable:
        final var fai = 40;

        // Khai báo một Inner class:
        class Inner {
            public Inner() {
                // ai: Variable 'ai' is accessed from within inner class, needs to be final or effectively final
                // effectively final: Biến cục bố, có nghĩa là khi khai báo xong cái là có giá trị luôn, sẽ không được gán lại lần nào nữa.
                System.out.println(si + " " + ii + " " + fai + " " + ai);
            }
        }

        new Inner();
    }

    public static void main(String[] args) {
        new Q53TestVariableEncapsulating().inner();
    }
}

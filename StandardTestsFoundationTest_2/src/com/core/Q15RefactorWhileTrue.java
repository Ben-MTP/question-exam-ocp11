package com.core;

/**
 * @author manhkm
 * @created 3/2/2025
 * @project question-exam
 * @description:
 */
public class Q15RefactorWhileTrue {
    public static void main(String[] args) {
//        caseUsingForLoop();
        caseUsingDoWhile();
    }

    /**
     * Luôn có một lần thực hiện và in ra dòng lệnh.
     * Điều này chỉ thay đổi cách hoạt động chứ không làm cho readable.
     */
    private static void caseUsingDoWhile() {
        do {
            System.out.println("Doing caseUsingDoWhile() >.<!");
        } while (!isDone());
    }

    private static void caseUsingForLoop() {
        for (; isDone(); ) {
            System.out.println("Doing caseUsingForLoop() >.<!");
        }
    }

    private static boolean isDone() {
        return true;
    }
}

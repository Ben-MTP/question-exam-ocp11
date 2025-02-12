package com.core.Q32;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class Q32Application {
    public static void main(String[] args) {
        Q32Parent object = new Q32Child();
        System.out.println(object.value);

        Q32Child object2 = new Q32Child();
        System.out.println(object2.value);
    }
}

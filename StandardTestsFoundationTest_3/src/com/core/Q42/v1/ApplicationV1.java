package com.core.Q42.v1;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class ApplicationV1 {
    public static void main(String[] args) {
        Parent obj = new Child();
        System.out.println(obj.getMessage());

        Parent obj2 = new Parent();
        System.out.println(obj2.getMessage());
    }
}

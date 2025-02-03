package com.core.Q52;

/**
 * @author manhkm
 * @created 21/1/2025
 * @project question-exam
 * @description: Anonymous inner class kế thừa từ một lớp cụ thể:
 */
public class Test {
    public static void main(String[] args) {
        // Anonymous inner class kế thừa từ Parent:
        Parent obj = new Parent() {
            @Override
            void display() {
                System.out.println("Anonymous inner class overriding Parent...");
            }
        };
        obj.display();

        // Gọi từ class gốc:
        Parent obj1 = new Parent();
        obj1.display();
    }
}

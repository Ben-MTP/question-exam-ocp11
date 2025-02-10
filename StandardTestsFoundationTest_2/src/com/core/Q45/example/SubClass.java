package com.core.Q45.example;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description:
 */
public class SubClass extends MyClass {
    public void showValue() {

        // Truy cập đến biến của MyClass:
        System.out.println("Value from subclass: " + super.value);

        // Gán giá trị mới:
        super.value = 50;
        System.out.println("New value from subclass: " + super.value);
    }
}

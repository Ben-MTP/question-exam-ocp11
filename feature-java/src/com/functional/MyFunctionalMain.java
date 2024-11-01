package com.functional;

/**
 * @author manhkm
 * @created 10/22/2024
 * @project question-exam
 * @description:
 */
public class MyFunctionalMain {
    public static void main(String[] args) {

        /**
         * Cách viết ngắn gọn thực hiện phương thức doSomething của MyFunctionalInterface.
         * message -> tham số truyền vào
         * **/
        MyFunctionalInterface func = (message) -> {
            System.out.println("Message: " + message);
        };

        func.doSomething("Hello, Lambda!!!");
    }
}

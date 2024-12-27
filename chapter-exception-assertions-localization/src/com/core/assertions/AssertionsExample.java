package com.core.assertions;

/**
 * @author manhkm
 * @created 27/12/2024
 * @project question-exam
 * @description:
 */
public class AssertionsExample {
    public static void main(String[] args) {

        int number = -1;
        assert number > 0 : "Number must be positive";
        System.out.println("Number is: " + number);
    }
}

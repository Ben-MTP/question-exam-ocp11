package com.functional;

import java.util.function.Function;

/**
 * @author manhkm
 * @created 5/2/2025
 * @project question-exam
 * @description: Chuyển đối một chuỗi thành số nguyên
 * Chuyển một số nguyên thành một số
 */
public class FunctionExample {
    public static void main(String[] args) {
        Function<String, Integer> stringToInteger = str -> {
            System.out.println("input: " + str);
            System.out.println("Execute anonymous lambda-expression Function<String, Integer>...");
            return str.length() * 100;
        };

        System.out.println("Number of result: " + stringToInteger.apply("Khong Minh Manh"));

    }
}

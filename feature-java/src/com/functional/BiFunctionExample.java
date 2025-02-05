package com.functional;

import java.util.function.BiFunction;

/**
 * @author manhkm
 * @created 5/2/2025
 * @project question-exam
 * @description:
 * Cộng hai số nguyên
 */
public class BiFunctionExample {
    public static void main(String[] args) {
        BiFunction<Integer, Integer, Integer> add = (a, b) -> {
            System.out.println("Input value: " + a + " and " + b);
            return a + b;
        };

        System.out.println(add.apply(10, 12));
    }
}

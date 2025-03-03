package com.core;

import java.util.function.Predicate;

/**
 * @author manhkm
 * @created 6/2/2025
 * @project question-exam
 * @description:
 *
 * Ví dụ sử dụng Predicate để kiểm tra đầu vào là một Integer có giá trị > 100 điểm hay không?
 */
public class Q30PredicateExample {
    public static void main(String[] args) {
        Predicate<Integer> predicate = (number) -> {
            System.out.println("Input: " + number);
            return number > 100;
        };

        System.out.println("Result of Testcase: " + predicate.test(90));
        System.out.println("Result of Testcase: " + predicate.test(101));
        System.out.println("Result of Testcase: " + predicate.test(100));
    }
}

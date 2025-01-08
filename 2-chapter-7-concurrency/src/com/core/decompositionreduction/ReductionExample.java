package com.core.decompositionreduction;

import java.util.Arrays;

/**
 * @author manhkm
 * @created 6/1/2025
 * @project question-exam
 * @description:
 */
public class ReductionExample {
    public static void main(String[] args) {
        System.out.println("ReductionExample started...");
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        int sum = Arrays.stream(numbers)
                .parallel()
                .reduce(0, Integer::sum);

        System.out.println("Final sum: " + sum);
    }
}
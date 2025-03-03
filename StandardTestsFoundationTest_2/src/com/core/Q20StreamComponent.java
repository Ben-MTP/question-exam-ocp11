package com.core;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author manhkm
 * @created 5/2/2025
 * @project question-exam
 * @description:
 *
 * Case 01: Tính tổng bình phương các số chẵn:
 */
public class Q20StreamComponent {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Stream<Integer> otherStream = numbers.stream()
                // Là các số chẵn:
                .filter((i) -> i % 2 == 0);

        System.out.println(otherStream.toArray());

    }

}

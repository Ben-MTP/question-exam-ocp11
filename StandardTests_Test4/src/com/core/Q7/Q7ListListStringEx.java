package com.core.Q7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author manhkm
 * @created 3/4/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q7ListListStringEx {
    // Khai báo một mảng List các List<String>

    // Làm phẳng List đó theo cách thông thường:

    public static void main(String[] args) {
        List<List<String>> data = Arrays.asList(
                Arrays.asList("A1", "A2", "A3"),
                Arrays.asList("A4", "A5", "A6"),
                Arrays.asList("A4", "A5", "A6"),
                Arrays.asList("A4", "A5", "A6"),
                Arrays.asList("A4", "A5", "A6")
        );

        executeWithNormalLoop(data);

        executeWithStreamAndFlatMap(data);

    }

    private static void executeWithStreamAndFlatMap(List<List<String>> data) {
        List<String> flatString = data.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());

        System.out.println(flatString);
    }

    private static void executeWithNormalLoop(List<List<String>> data) {
        List<String> response = new ArrayList<>();
        for (List<String> item : data) {
            for (String _item : item) {
                response.add(_item);
            }
        }

        System.out.println(response);
    }
}

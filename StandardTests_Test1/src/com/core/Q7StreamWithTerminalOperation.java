package com.core;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author manhkm
 * @created 28/2/2025
 * @project StandardTests_Test1
 * @description:
 *
 * Dạng collection không thể chứa dữ liệu primitive type data
 */
public class Q7StreamWithTerminalOperation {
    public static void main(String[] args) {
        List<Character> ratings = Arrays.asList('U', 'R', 'A');
        ratings.stream()
                // Lọc các phần tử:
                .filter(x -> x == 'A')
                // In ra giá trị cũ A
                .peek(x -> System.out.println("Old Rating " + x))
                // Biến đổi giá trị A thành R -> Nhưng trên luồng mới
                .map(x -> x == 'A' ? 'R' : x)
                // Terminal Operation:
//                 .forEach(x -> System.out.println("New Rating " + x));
                .collect(Collectors.toList());  // Trên luồng cũ

    }
}

package com.core.functionalinterfaceex;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author manhkm
 * @created 13/1/2025
 * @project question-exam
 * @description:
 *
 * Biến đổi từ kiểu String sang Integer:
 */
public class FunctionEx {
    public static void main(String[] args) {
        List<String> names = List.of("Alice", "Bob");
        List<Integer> lengths = names.stream()
//                .map(String::length)
                .map(str -> {
                    return str.length() * 100;
                })
                .collect(Collectors.toList());
        System.out.println(lengths);
    }
}

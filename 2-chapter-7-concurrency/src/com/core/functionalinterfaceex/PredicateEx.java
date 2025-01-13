package com.core.functionalinterfaceex;

import java.util.List;

/**
 * @author manhkm
 * @created 13/1/2025
 * @project question-exam
 * @description: In ra các giá trị bắt đầu với chữ cái A:
 */
public class PredicateEx {
    public static void main(String[] args) {
        List<String> names = List.of("Alice", "Bob", "Charlie");
        names.stream()
                .filter(name -> name.startsWith("A"))
                .forEach(System.out::println);
    }
}

package com.core.functionalinterfaceex;

import java.util.List;

/**
 * @author manhkm
 * @created 13/1/2025
 * @project question-exam
 * @description:
 */
public class ConsumerEx {
    public static void main(String[] args) {
        List<String> items = List.of("apple", "banana", "cherry");
        items.forEach(item -> {
            System.out.println(item.toUpperCase());
        });
    }
}

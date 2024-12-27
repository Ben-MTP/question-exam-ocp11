package com.functional.biconsumer;

import java.util.function.BiConsumer;

/**
 * @author manhkm
 * @created 18/12/2024
 * @project java-feature
 * @description:
 */
public class BiConsumerExample {
    public static void main(String[] args) {

        BiConsumer<String, Integer> biConsumer = (name, age) -> {
            System.out.println("Name: " + name + ", age: " + age);
        };

        biConsumer.accept("Đạt", 18);
    }
}

package com.functional.consumer;

import java.util.function.Consumer;

/**
 * @author manhkm
 * @created 18/12/2024
 * @project java-feature
 * @description:
 */
public class ConsumerExample {
    public static void main(String[] args) {

        Consumer<String> consumer = message -> {
            System.out.println("Message : " + message);
        };

        consumer.accept("Example, Consumer!");
    }
}

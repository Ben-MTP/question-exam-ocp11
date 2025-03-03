package com.core;

import java.util.stream.IntStream;

/**
 * @author manhkm
 * @created 24/2/2025
 * @project question-exam
 * @description:
 */
public class Q39IntStreamExample {
    public static void main(String[] args) {

        Object v1 = IntStream.rangeClosed(10, 15)
                .boxed()
                .filter(x -> x > 12)
                .parallel()
                .findAny();

        Object v2 = IntStream.rangeClosed(10, 15)
                .boxed()
                .filter(x -> x > 12)
                .sequential()
                .findAny();

        System.out.println(v1 + ":" + v2);
    }
}

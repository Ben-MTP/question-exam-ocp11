package com.core.parallelstreams;

import java.util.stream.IntStream;

/**
 * @author manhkm
 * @created 6/1/2025
 * @project question-exam
 * @description:
 *
 * Chưa rõ cách sử dụng của Paralled này.
 * Bài toán thực tế khi dùng với case này là gì?
 */
public class ParallelStreamExample {
    public static void main(String[] args) {
        System.out.println("ParallelStreamExample started...");
        IntStream.range(1, 10).parallel().forEach(i -> {
            System.out.println(Thread.currentThread().getName() + " processed " + i);
        });
    }
}

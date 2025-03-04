package com.core;

import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * @author manhkm
 * @created 4/3/2025
 * @project StandardTests_Test1
 * @description:
 */
public class Q29ArrayToStream {
    public static void main(String[] args) {
        int[][] iaa = {
                {1, 2},
                {3, 4},
                {5, 6}
        };

        long count = Stream.of(iaa).flatMapToInt(IntStream::of)     // Chuyển int[][] thành Stream:
                .map(i -> i + 1)            // Tăng mỗi giá trị lên 1
                .filter(i -> i % 2 != 0)    // In ra các số lẻ
                .peek(System.out::print)    // In từng số lẻ ra màn hình
                .count();                   // Đếm số lượng số lẻ

        System.out.println(count);


    }
}

package com.core;

import java.util.function.Function;

/**
 * @author manhkm
 * @created 28/2/2025
 * @project StandardTests_Test1
 * @description:
 */
public class Q10UsingFunctional {
    public static void main(String[] args) {
        // Lambda expression:
        Function<Integer, String> func1 = (a) -> Integer.toHexString(a);
        System.out.println(func1.apply(255));
        System.out.println(func1.apply(10));

        // Sử dụng Method Reference:
        Function<Integer, String> func2 = Integer::toHexString;
        System.out.println(func2.apply(255));
        System.out.println(func2.apply(10));

        // Sử dụng lambda với kiểu dữ liệu rõ ràng:
        Function<Integer, String> func3 = (Integer a) -> Integer.toHexString(a);
        System.out.println(func3.apply(255));
        System.out.println(func3.apply(10));
    }
}

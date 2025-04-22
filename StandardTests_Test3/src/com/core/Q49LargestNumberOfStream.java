package com.core;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * @author manhkm
 * @created 22/4/2025
 * @project StandardTests_Test3
 * @description:
 */
public class Q49LargestNumberOfStream {
    public static void main(String[] args) {
        List<Integer> ls = Arrays.asList(10, 47, 33, 23);
        int max = executeLargestNumber(ls); // INSERT CODE HERE;
        System.out.println(max);
    }

    private static int executeLargestNumber(List<Integer> ls) {
//        return ls.stream().map(a -> a).max();
        return ls.stream().max(Comparator.comparing(a -> a)).get();
//        return ls.stream().reduce((a, b) -> a > b ? a : b);
    }
}

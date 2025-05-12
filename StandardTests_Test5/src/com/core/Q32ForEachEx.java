package com.core;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * @author manhkm
 * @created 12/5/2025
 * @project StandardTests_Test5
 * @description:
 */
public class Q32ForEachEx {
    public static void main(String[] args) {
        List<String> strList = Arrays.asList("a", "aa", "aaa");
        Function<String, Integer> f = x -> x.length();
        Consumer<Integer> c = x -> System.out.println("Len: " + x + " ");
        Predicate<String> p = x -> "".equals(x);
        // strList.forEach(c);

    }
}

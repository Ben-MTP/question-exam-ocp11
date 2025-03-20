package com.core;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * @author manhkm
 * @created 20/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q32IntStreamMapToObjEx {

    public static void main(String[] args) {
        List<String> countries = List.of("US", "UK", "India", "Argentina");
        List<String> capitals = List.of("Washington DC", "London", "New Delhi");

        Stream<String> is = IntStream
                .range(0, Math.min(countries.size(), capitals.size()))
                .mapToObj(i -> {
                   return countries.get(i) + " " + capitals.get(i);
                });

        is.forEach(System.out::println);
    }
}

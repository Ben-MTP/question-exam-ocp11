package com.core.parallelstreams;

import java.util.List;
import java.util.concurrent.ConcurrentMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author manhkm
 * @created 13/1/2025
 * @project question-exam
 * @description:
 */
public class GroupingByConcurrent {
    public static void main(String[] args) {
        var ohMy = Stream.of("lions", "tigers", "bears").parallel();

        ConcurrentMap<Integer, List<String>> map = ohMy
                .collect(Collectors.groupingByConcurrent(String::length));
        System.out.println(map);
    }
}

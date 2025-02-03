package com.core;

import java.util.NavigableMap;
import java.util.TreeMap;

/**
 * @author manhkm
 * @created 3/2/2025
 * @project question-exam
 * @description:
 */
public class Q14NavigableMap {
    public static void main(String[] args) {
        NavigableMap<Integer, String> map = new TreeMap<>();
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        System.out.println(map);
        System.out.println(map.lowerEntry(2));
        System.out.println(map.higherEntry(2));
    }
}

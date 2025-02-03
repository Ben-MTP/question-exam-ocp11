package com.core;

import java.util.HashMap;
import java.util.TreeMap;

/**
 * @author manhkm
 * @created 3/2/2025
 * @project question-exam
 * @description:
 */
public class Q13KeyValueStore {
    public static void main(String[] args) {
        /** Using concrete implementation of Map -> HashMap **/
//        implementHashMap();

        /** Using concrete implementation of Map -> TreeMap **/
        implementTreeMap();
    }

    /**
     * TreeMap lưu trữ dạng key-value và sắp xếp key theo thứ tự tự nhieen hoặc theo Comparator được chỉ định
     */
    private static void implementTreeMap() {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(4, "C++");
        map.put(1, "Java???");
        map.put(2, "Python+++");
        System.out.println(map);
    }

    private static void implementHashMap() {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Java");
        map.put(2, "Java");
        map.put(3, "Java");

        System.out.println(map);
    }
}

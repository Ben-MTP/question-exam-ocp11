package com.core;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.TreeMap;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description:
 */
public class Q37KeyValueAndSorted {
    public static void main(String[] args) {
//        usingLinkedHashSet();
//        usingLinkedHashMap();
        usingTreeMap();
    }

    /**
     * Sử dụng TreeMap đảm bảo thứ tự hiển thị theo key.
     */
    private static void usingTreeMap() {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(3, "Charlie");
        map.put(1, "Alice");
        map.put(2, "Bob");

        System.out.println("TreeMap elements: ");
        for (Map.Entry<Integer, String> item : map.entrySet()) {
            System.out.print(item.getKey() + "-" + item.getValue() + ", ");
        }
    }

    private static void usingLinkedHashMap() {
        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();
        map.put(1, "Alice");
        map.put(2, "Bob");
        map.put(3, "Charlie");

        System.out.println("LinkedHashMap elements: ");
        for (Map.Entry<Integer, String> item : map.entrySet()) {
            System.out.print(item.getKey() + "-" + item.getValue() + ", ");
        }
    }

    private static void usingLinkedHashSet() {
        LinkedHashSet<String> set = new LinkedHashSet<>();
        set.add("Alice");
        set.add("Bob");
        set.add("Charlie");

        System.out.println("LinkedHashSet elements: ");
        for (String item : set) {
            System.out.print(item + ", ");
        }
    }
}

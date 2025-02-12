package com.core;

import java.util.*;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class Q23CollectionIsInterface {
    public static void main(String[] args) {
        // 1. Using Set Interface:
        Set<String> set = new HashSet<>();

        // Có thứ tự khi insert vào:
        Set<String> set2 = new LinkedHashSet<>();

        // Có sự sắp xếp theo:
        Set<String> set3 = new TreeSet<>();

        set3.add("b");
        set3.add("a");
        set3.add("c");
        System.out.println(set3);

        // 2. BitSet: tập hợp các bit có thẻ thay đổi kích thước, dùng để quản lý cờ (flags)
        BitSet bitSet = new BitSet();
        bitSet.set(1);
        bitSet.set(3);

        System.out.println(bitSet);

        // 4. Collection là interface gốc của Java Collection Framework
        // Collection -> List, Set, Queue
        // Collection không chứa Map

        Collection<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        System.out.println(numbers);

        // 5. Map - Lưu trữ cặp key-value:
        // HashMap, TreeMap, LinkedHashMap, Hashtable:

        Map<Integer, String> map = new HashMap<>();

        Map<Integer, String> map2 = new TreeMap<>();

        Map<Integer, String> map3 = new LinkedHashMap<>();

        Map<Integer, String> map4 = new Hashtable<>();

        // 6. NavigableMap là một interface mở rộng từ SortedMap
        // Hỗ trợ các phương thức tìm kiếm key gần như: higherKey, lowerKey, ceilingKey, floorKey
        // TreeMap là một implement NavigableMap:

        NavigableMap<Integer, String> map5 = new TreeMap<>();
        map5.put(1, "Java");
        map5.put(2, "Python");
        map5.put(5, "C++");

        System.out.println(map5.higherKey(3));
    }
}

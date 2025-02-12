package com.core;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class Q24ConcurrentHashMapMethod {
    public static void main(String[] args) {
        // Tạo một ConcurrentMap
        ConcurrentMap<String, Integer> map = new ConcurrentHashMap<>();

        map.put("A", 1);
        map.put("B", 2);

        // Sử dụng putIfAbsent - thêm vào map nếu key vắng mặt:
        map.putIfAbsent("A", 100);
        map.putIfAbsent("C", 200);

        System.out.println(map);
    }
}

package com.core;

import java.util.HashMap;

/**
 * @author manhkm
 * @created 13/5/2025
 * @project StandardTests_Test5
 * @description:
 */
public class Q33ForEachMapEx {
    public static void main(String[] args) {

        HashMap<Integer, String> hm = new HashMap<>();
        hm.put(1, "a");
        hm.put(2, "b");
        hm.put(3, "c");
        hm.put(4, "d");

        hm.forEach((key, value) -> System.out.printf("%d %s \n", key, value));
    }
}

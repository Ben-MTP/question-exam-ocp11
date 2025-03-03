package com.core;

/**
 * @author manhkm
 * @created 3/3/2025
 * @project StandardTests_Test1
 * @description:
 */
public class Q22BreakTest {
    public static void main(String[] args) {
        int i = 0, j = 5;
        lab1:
        for (; ; i++) {
            for (; ; --j) if (i > j) break lab1;
        }
        System.out.println(" i = " + i + ", j = " + j);
    }
}

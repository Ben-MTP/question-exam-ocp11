package com.core;

/**
 * @author manhkm
 * @created 19/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q15PrePostIncrementEx {
    public static void main(String[] args) {
        int i;
        int j;
        for (i = 0, j = 0; j < 1; ++j, i++) {
            System.out.println(i + " " + j);
        }
        System.out.println(i + " " + j);
    }
}

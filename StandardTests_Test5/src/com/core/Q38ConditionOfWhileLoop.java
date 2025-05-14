package com.core;

/**
 * @author manhkm
 * @created 13/5/2025
 * @project StandardTests_Test5
 * @description:
 */
public class Q38ConditionOfWhileLoop {
    public static void main(String[] args) {
        var b = false;
        var i = 1;
        do {
            i++;
        } while (b = !b);
        System.out.println(i);
    }
}

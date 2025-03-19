package com.core;

/**
 * @author manhkm
 * @created 18/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q6LabelForWhileEx {
    public static void main(String[] args) {
        int x = 0;
        labelA: for (var i = 10; i < 0; i--) {
            var j = 0;
            labelB:
            while (j < 100) {
                if(j > i) break labelB;
                if(i == j) {
                    x++;
                    continue labelA;
                }
                j++;
            }
            x--;
        }
        System.out.println(x);
    }
}

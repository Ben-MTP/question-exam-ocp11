package com.core;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description:
 */
public class Q51ConversionCasting {
    public static void main(String[] args) {
        int i = 1234567890;
        float f = i;
        System.out.println((int) f);
        System.out.println(i - (int)f);
    }
}

package com.core;

/**
 * @author manhkm
 * @created 3/2/2025
 * @project question-exam
 * @description:
 */
public class Q6NumberFormatUnderscores {
    public static void main(String[] args) {
        double d = 10_000_000;
        int hex = 0xCAFE_BABE;
        float f = 9898_7878.333_333f;
        int bin = 0b111_000_1100_1100;

        System.out.println(d);
        System.out.println(hex);
        System.out.println(f);
        System.out.println(bin);
    }
}

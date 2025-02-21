package com.core;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class Q14ComplexFunction {
    public static void main(String[] args) {
        float foo = 2, bar = 3, baz = 4;
        float mod1 = foo % baz, mod2 = baz % foo;
        float val = mod1 > mod2 ? bar : baz;
        System.out.println(val);
    }
}

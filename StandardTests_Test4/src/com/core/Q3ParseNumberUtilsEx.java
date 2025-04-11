package com.core;

/**
 * @author manhkm
 * @created 3/4/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q3ParseNumberUtilsEx {
    public static void main(String[] args) {
        String str = "10";
        int iVal = 0;
        Double dVal = 0.0;

        iVal = Integer.parseInt(str, 2);
        System.out.println(iVal);
    }
}

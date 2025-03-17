package com.core;

/**
 * @author manhkm
 * @created 10/3/2025
 * @project StandardTests_Test1
 * @description:
 */
public class Q18ScopeIntegerOfMethod {

    public static Integer wiggler(Integer x) {
        Integer y = x + 10;
        x++;
        System.out.println(x);
        return y;
    }

    public static void main(String[] args) {
        Integer dataWrapper = new Integer(5);
        Integer value = wiggler(dataWrapper);
        System.out.println(dataWrapper + value);
    }
}

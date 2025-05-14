package com.core;

import java.util.Arrays;
import java.util.List;
import java.util.function.DoubleFunction;

/**
 * @author manhkm
 * @created 14/5/2025
 * @project StandardTests_Test6
 * @description:
 */
public class Q5DoubleFunctionEx {
    public static void main(String[] args) {
        List<Double> dList = Arrays.asList(10.0, 12.0);
        DoubleFunction df = x -> x + 10;
//        dList.stream().forEach(df);
        dList.stream().forEach(d -> System.out.println(d));
    }
}

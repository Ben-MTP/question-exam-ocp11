package com.core;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author manhkm
 * @created 20/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q29ForEachLambdaExpressionInListEx {
    public static void main(String[] args) {

        List<Double> dList = Arrays.asList(10.0, 12.0);

        AtomicInteger index = new AtomicInteger();
        dList.forEach(x -> {
//            x = x + 10;
            dList.set(index.get(), dList.get(index.get()) + 10);
            index.getAndIncrement();
        });

//        for(int i = 0; i < dList.size(); i++) {
//            dList.set(i, dList.get(i) + 10);
//        }

        dList.forEach(x -> System.out.println(x));
    }
}

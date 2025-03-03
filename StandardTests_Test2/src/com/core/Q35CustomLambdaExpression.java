package com.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author manhkm
 * @created 24/2/2025
 * @project question-exam
 * @description:
 */
public class Q35CustomLambdaExpression {

    Map<String, List<Double>> groupedValues = new HashMap<>();

    public static void main(String[] args) {

    }

    public void process(String name, Double value) {
        List<Double> values = groupedValues.computeIfAbsent(name, k -> new ArrayList<Double>());
        values.add(value);
    }


}

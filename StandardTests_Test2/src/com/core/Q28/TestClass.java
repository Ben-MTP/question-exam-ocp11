package com.core.Q28;

import java.util.Arrays;
import java.util.List;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class TestClass {
    public static void main(String[] args) {
        List<Integer> ls = Arrays.asList(1, 2, 3);

        ls.stream()
                .map(MyProcessor::new)
                .forEach(MyProcessor::process);
    }
}

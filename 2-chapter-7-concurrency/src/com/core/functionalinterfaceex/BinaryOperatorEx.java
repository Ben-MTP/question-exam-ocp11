package com.core.functionalinterfaceex;

import java.text.MessageFormat;
import java.util.function.BinaryOperator;

/**
 * @author manhkm
 * @created 13/1/2025
 * @project question-exam
 * @description:
 */
public class BinaryOperatorEx {
    public static void main(String[] args) {
        BinaryOperator<Integer> multiply = (a, b) -> {
//            System.out.println(String.format("Execute with param: %d * %d", a, b));
            System.out.println(MessageFormat.format("Execute with param: {0} * {1}", a, b));
            return a * b;
        };
        System.out.println(multiply.apply(3, 4));
    }
}

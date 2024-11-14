package com.core;

import java.util.function.IntFunction;

/**
 * @author manhkm
 * @created 11/14/2024
 * @project question-exam
 * @description:
 */
public class IntFunctionMain {
    public static void main(String[] args) {
        IntFunction<Float> ob = a -> a / 2.0f;

        /**
         * Giá trị nhận vào hàm apply là kiểu int
         * -> được định nghĩa trong phần triển khai lambda expression
         */
        int param = 3;
        System.out.println("Value of IntFunction<" + param + ">: " + ob.apply(param));
    }
}

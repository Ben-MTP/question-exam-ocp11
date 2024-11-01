package com.lambda;

/**
 * @author manhkm
 * @created 10/22/2024
 * @project question-exam
 * @description:
 */
public class LambdaExpressionMain {
    public static void main(String[] args) {
        Sayable s = (arg1) -> {
            return "Call method arg: " + arg1;
        };

        System.out.println(s.say1("manhkm"));
    }
}

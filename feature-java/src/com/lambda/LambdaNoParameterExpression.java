package com.lambda;

/**
 * @author manhkm
 * @created 20/3/2025
 * @project feature-java
 * @description:
 */
public class LambdaNoParameterExpression {
    public static void main(String[] args) {
        Hello hello = () -> {
            return "Say Hello() with no arg";
        };

        System.out.println(hello.sayHello());
    }

    @FunctionalInterface
    interface Hello {
        String sayHello();
    }
}

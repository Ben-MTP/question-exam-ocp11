package com.lambda;

/**
 * @author manhkm
 * @created 20/3/2025
 * @project feature-java
 * @description:
 */
public class LambdaOneParameterExpression {
    public static void main(String[] args) {
        Hello hello = (name) -> {
            return "Say hello " + name;
        };

        System.out.println(hello.sayHello("manhkm"));
    }

    @FunctionalInterface
    public interface Hello {
        String sayHello(String name);
    }
}

package com.lambda;

/**
 * @author manhkm
 * @created 20/3/2025
 * @project feature-java
 * @description:
 */
public class LambdaMultipleParameterExpression {
    public static void main(String[] args) {

        Hello hello = (name1, name2, name3) -> {
            return "Say hello " + name1 + " " + name2 + " " + name3;
        };

        System.out.println(hello.sayHello("manhkm", "vuongtn", "phuoclt"));

    }

    @FunctionalInterface
    public interface Hello {
        String sayHello(String name1, String name2, String name3);
    }
}

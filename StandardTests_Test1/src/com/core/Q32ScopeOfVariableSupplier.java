package com.core;

import java.util.function.Supplier;

/**
 * @author manhkm
 * @created 4/3/2025
 * @project StandardTests_Test1
 * @description:
 */
public class Q32ScopeOfVariableSupplier {
    public static void main(String[] args) {
        Employee e = new Employee();
        Supplier<Employee> se = () -> {
            e.age = 40;
            return e;
        };

        e.age = 50;
        System.out.println(se.get().age);

    }
}


class Employee {
    int age;
}
package com.core.storingdata;

import java.io.Serializable;

/**
 * @author manhkm
 * @created 15/1/2025
 * @project question-exam
 * @description:
 */
public class Gorilla implements Serializable {
    private String name;
    private int age;

    public Gorilla() {
    }

    public Gorilla(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Gorilla{" + "name='" + name + '\'' + ", age='" + age + '\'' + '}';
    }
}

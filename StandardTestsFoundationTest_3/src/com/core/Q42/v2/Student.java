package com.core.Q42.v2;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class Student extends Person {
    private String major;

    public Student() {

    }

    public Student(String name, int age, String major) {
        super(name, age);
        this.major = major;
    }

    public String getMajor() {
        return major;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + getName() + '\'' +
                ", age='" + getAge() + '\'' +
                ", major='" + major + '\'' +
                '}';
    }
}

package com.core.Q29;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class Student {
    private String name;
    private int marks;

    public Student() {
    }

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public void addMarks(int m) {
        this.marks += m;
    }

    public void debug() {
        System.out.println(name + ":" + marks);
    }
}

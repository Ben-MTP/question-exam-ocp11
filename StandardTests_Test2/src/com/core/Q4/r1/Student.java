package com.core.Q4.r1;

import java.io.Serializable;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class Student implements Serializable {
    public static final long serialVersionUID = 1;
    public String id = "S111";
    public String name;
    public String grade;
    public int age = 15;

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", grade='" + grade + '\'' +
                ", age=" + age +
                '}';
    }
}

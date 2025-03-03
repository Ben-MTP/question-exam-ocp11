package com.core.Q4.w1;

import java.io.Serializable;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class Student implements Serializable {
    public static final long serialVersionUID = 1;
    public String name;
    public String grade;

    @Override
    public String toString() {
        return "Student{" + "name='" + name + '\'' + ", grade='" + grade + '\'' + '}';
    }
}

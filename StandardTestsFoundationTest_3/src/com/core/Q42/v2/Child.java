package com.core.Q42.v2;

/**
 * @author manhkm
 * @created 12/2/2025
 * @project question-exam
 * @description:
 */
public class Child extends Parent {
    @Override
    public Student getInfo() {
        Person person = super.getInfo();
        Student student = new Student(person.getName(), person.getAge(), "CNTT");
        return student;
    }


}

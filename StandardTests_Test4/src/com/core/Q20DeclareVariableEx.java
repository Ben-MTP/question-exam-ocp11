package com.core;

import java.util.ArrayList;

/**
 * @author manhkm
 * @created 19/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q20DeclareVariableEx {
    //    var student = new ArrayList<Student>();
    public static void main(String[] args) {

        var student = new Student();
        var allStudents = new ArrayList<>();

        allStudents.add(student);
        for(var s : allStudents) {
            System.out.println(s);
        }

//        Student s2 = allStudents.get(0);

        var var = "what???";
        System.out.println(var);
    }
}

class Student {

}

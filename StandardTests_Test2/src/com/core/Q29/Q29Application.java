package com.core.Q29;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class Q29Application {
    public static void main(String[] args) {
        List<Student> slist = Arrays.asList(
                new Student("S1", 40),
                new Student("S2", 35),
                new Student("S3", 30)
        );

        Consumer<Student> increaseMarks = s -> s.addMarks(10);

        slist.forEach(increaseMarks);

        slist.stream().forEach(Student::debug);
    }
}

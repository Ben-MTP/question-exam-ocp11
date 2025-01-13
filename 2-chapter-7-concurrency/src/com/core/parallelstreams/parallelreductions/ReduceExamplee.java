package com.core.parallelstreams.parallelreductions;

import java.util.List;

/**
 * @author manhkm
 * @created 13/1/2025
 * @project question-exam
 * @description:
 */
public class ReduceExamplee {
    public static void main(String[] args) {
        System.out.println(List.of('w', 'o', 'l', 'f')
                .parallelStream()
                .reduce("", (s1, c) -> s1 + c, (s2, s3) -> s2 + s3));
    }
}

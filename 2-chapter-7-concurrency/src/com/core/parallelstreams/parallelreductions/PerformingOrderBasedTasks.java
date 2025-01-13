package com.core.parallelstreams.parallelreductions;

import java.util.List;

/**
 * @author manhkm
 * @created 13/1/2025
 * @project question-exam
 * @description:
 */
public class PerformingOrderBasedTasks {

    public static void main(String[] args) {
        System.out.println(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .parallelStream()
                .findAny().get());
    }

}

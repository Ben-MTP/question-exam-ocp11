package com.core.parallelstreams.creatingparallel;

import java.util.List;
import java.util.stream.Stream;

/**
 * @author manhkm
 * @created 13/1/2025
 * @project question-exam
 * @description:
 */
public class CallParallelStreamOfCollectionEx {
    public static void main(String[] args) {

        // Create Stream from Collection:
        Stream<Integer> s3 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).parallelStream();

        // Print data of stream:
        s3.forEach(s -> {
            System.out.print(s + " ");
        });
    }
}

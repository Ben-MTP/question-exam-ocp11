package com.core.parallelstreams.creatingparallel;

import java.util.List;
import java.util.stream.Stream;

/**
 * @author manhkm
 * @created 13/1/2025
 * @project question-exam
 * @description:
 *
 * Execute calling parallel() từ một Stream đã tồn tại trước đó
 * Sẽ không đảm bảo thứ tự in ra của Stream là đúng theo dữ liệu gốc:
 */
public class CallParallelEx {
    public static void main(String[] args) {
        Stream<Integer> s1 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).stream();

        // Create new Stream from existing stream:
        Stream<Integer> s2 = s1.parallel();

        // Print data of Stream:
        s2.forEach(s -> {
            System.out.print(s + " ");
        });
    }
}

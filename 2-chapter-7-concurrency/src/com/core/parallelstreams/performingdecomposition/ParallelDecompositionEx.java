package com.core.parallelstreams.performingdecomposition;

import java.util.List;

/**
 * @author manhkm
 * @created 13/1/2025
 * @project question-exam
 * @description:
 */
public class ParallelDecompositionEx {

    private static int doWork(int input) {
        try {
            Thread.sleep(5_000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return input;
    }

    /**
     * Using method: stream và streamParallel
     * Using method: forEach vs forEachOrdered
     *
     * forEach -> không đảm bảo thứ tự được, vì nó xử lý parallel
     * forEachOrdered -> đảm bảo thứ tự theo dữ liệu gốc
     *
     * @param args
     */
    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        Integer[] data = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        List.of(data)
                .stream()
                .map(w -> doWork(w))
                .forEachOrdered(s -> System.out.print(s + " "));

        System.out.println();

        var timeTaken = (System.currentTimeMillis() - start) / 1000;
        System.out.println("Time: " + timeTaken + " seconds");
    }
}

package com.core;

/**
 * @author manhkm
 * @created 28/4/2025
 * @project StandardTests_Test5
 * @description:
 */
public class Q3Array2DEx {
    public static void main(String[] args) {
        int[] a[] = new int[5][4];
        int b[][] = new int[5][4];

        // Phải khai báo hàng trước - cột sau
        // int c[][] = new int[][4];
        int[] d[] = new int[4][];
        int[][] e = new int[5][4];
        var f = new int[5][4];

        // Khi báo var sẽ không đi kèm[] -> rõ ràng quá cũng không tốt
        // var[] a[] = new int[5][4];
        // var[][] g = new int[5][4];
    }
}

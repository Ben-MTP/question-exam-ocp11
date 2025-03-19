package com.core;

/**
 * @author manhkm
 * @created 19/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q26Array2DEx {
    public static void main(String[] args) {
        // Khai báo mảng 2 chiều:
        // int[][] a = new int[2][4];

        int[][] a = new int[2][];
        a[0] = new int[2];
        a[1] = new int[4];


        // assign data:
        a[0][0] = 1;
        a[0][1] = 2;


        a[1][0] = 3;
        a[1][1] = 4;
        a[1][2] = 5;
        a[1][3] = 6;

        // Duyệt mảng 2 chiều:
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

    }
}

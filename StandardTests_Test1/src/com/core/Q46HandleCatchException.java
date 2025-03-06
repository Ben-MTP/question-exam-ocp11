package com.core;

/**
 * @author manhkm
 * @created 6/3/2025
 * @project StandardTests_Test1
 * @description:
 */
public class Q46HandleCatchException {
    public static void main(String[] args) {
        int x = 10, y = 20;
        int dx, dy;
        try {
            dx = x % 5;
            dy = y / dx;
        } catch (ArithmeticException ae) {
            System.out.println("Caught AE");
            dx = 2;
            dy = y / dx;
//            throw new ArithmeticException("Lỗi rồi, throw new exception here");
        }

        x = x / dx;
        y = y / dy;
        System.out.println(dx + " " + dy);
        System.out.println(x + " " + y);
    }
}

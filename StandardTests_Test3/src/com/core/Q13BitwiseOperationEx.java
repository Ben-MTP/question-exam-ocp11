package com.core;

/**
 * @author manhkm
 * @created 15/4/2025
 * @project StandardTests_Test3
 * @description:
 */
public class Q13BitwiseOperationEx {
    public static void main(String[] args) {
        int op1 = 3;
        int op2 = 5;
        executeWithBitwiseAND(op1, op2);
        executeWithBitwiseOR(op1, op2);
    }

    private static void executeWithBitwiseOR(int op1, int op2) {
        int result = op1 | op2;
        System.out.println(op1 + " | " + op2 + " = " + result);
    }

    private static void executeWithBitwiseAND(int op1, int op2) {
        int result = op1 & op2;
        System.out.println(op1 + " & " + op2 + " = " + result);
    }
}

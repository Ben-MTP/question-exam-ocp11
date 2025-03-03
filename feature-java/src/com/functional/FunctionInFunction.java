package com.functional;

/**
 * @author manhkm
 * @created 5/2/2025
 * @project question-exam
 * @description:
 */
public class FunctionInFunction {
    public static void main(String[] args) {
        method1();

        // Truyền làm đối số trong lúc triển khai
        int result = method2(method1());
        System.out.println(result);
    }

    private static int method1() {
        return 1;
    }

    // Không thể truyền trực tiếp function vào làm đối số trong lúc tạo hàm:
    public static int method2(int number) {
        return number + 2;
    }
}

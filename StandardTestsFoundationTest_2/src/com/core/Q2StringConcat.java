package com.core;

/**
 * @author manhkm
 * @created 22/1/2025
 * @project question-exam
 * @description:
 *
 * Giá trị sau khi được concat -> sẽ tạo xuống Object mới.
 * Nếu giá trị trong concat là null -> Throw Exception: NullPointerException
 */
public class Q2StringConcat {
    public static void main(String[] args) {
        String abc = "";
        abc = abc.concat("abc");
        String temp = abc;
//        String concatValue = null;
//        abc.concat(concatValue);

        System.out.println(abc.hashCode());
        System.out.println(temp.hashCode());
    }
}

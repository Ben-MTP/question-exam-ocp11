package com.core;

/**
 * @author manhkm
 * @created 20/1/2025
 * @project question-exam
 * @description:
 */
public class Q31StringObject {
    public static void main(String[] args) {
        // repeat:
        String str = "abc";
        String result = str.repeat(3);
        System.out.println(result);

        // equalsIgnoreCase:
        String str1 = "Hello";
        String str2 = "hellO";
        System.out.println(str1.equalsIgnoreCase(str2));

        // intern:
        String str3 = new String("abc");
        String str4 = str3.intern();
        System.out.println(str3 == str4);
        System.out.println(str4 == "abc");

        // compareTo:
        String str5 = "apple";
        String str6 = new String("apple");
        // compareTo: string or new String:
        System.out.println(str5.compareTo(str6));


    }
}

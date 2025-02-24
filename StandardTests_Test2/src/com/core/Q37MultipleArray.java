package com.core;

/**
 * @author manhkm
 * @created 24/2/2025
 * @project question-exam
 * @description:
 */
public class Q37MultipleArray {
    public static void main(String args[]){
        String[][][] arr  = {{ { "a", "b" , "c"}, { "d", "e", null } },
                { {"x"}, null },{{"y"}},{ { "z","p"}, {} }
        };
        System.out.println(arr[0][1][2]);
        System.out.println(arr[0][0][0]);
    }
}

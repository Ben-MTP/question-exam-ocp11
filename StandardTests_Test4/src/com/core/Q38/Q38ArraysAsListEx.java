package com.core.Q38;

import java.util.Arrays;
import java.util.List;

/**
 * @author manhkm
 * @created 14/4/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q38ArraysAsListEx {
    public static void main(String[] args) {

        String[] array = {"a", "b", "c", "d"};
        List<String> list = Arrays.asList(array);

        list.set(0, "manhkm");
        array[1] = "y";

        printData(array);
        printData(list);

//        list.add("z");
//        list.remove(1);
    }

    public static void printData(String[] arr) {
        System.out.println("Array: " + Arrays.toString(arr));
    }

    public static void printData(List<String> list) {
        System.out.println(" List: " + list);
    }
}

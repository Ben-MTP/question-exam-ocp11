package com.core.Q30;

import java.util.ArrayList;
import java.util.List;

/**
 * @author manhkm
 * @created 20/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q30ArrayListNoImmutableEx {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        for(int i = 0; i < 10; i++) {
            list.add(String.valueOf(i));
            System.out.println(System.identityHashCode(list));
        }
    }
}

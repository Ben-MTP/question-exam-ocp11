package com.core.Q53;

import java.util.ArrayList;
import java.util.List;

/**
 * @author manhkm
 * @created 13/2/2025
 * @project question-exam
 * @description:
 */
public class Q53SafeVarargsExample {

    // In ra thông tin một tập các List, chứ không phải là một tập String.
    @SafeVarargs
    private void print(List... names) {
        for (List<String> name : names) {
            System.out.println(name);
        }
    }

    public static void main(String[] args) {
        Q53SafeVarargsExample obj = new Q53SafeVarargsExample();
        List<List<String>> data = new ArrayList<>();

        int numOfList = 10;
        for (int i = 0; i < numOfList; i++) {
            List<String> list = new ArrayList<>();
            list.add("Khong_" + i);
            list.add("Minh_" + i);
            list.add("Manh_" + i);

            data.add(list);
        }

        obj.print(data);
    }
}

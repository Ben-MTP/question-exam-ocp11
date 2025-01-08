package com.core.concurrentcollections.copyonwritearraylist;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * @author manhkm
 * @created 6/1/2025
 * @project question-exam
 * @description:
 *
 * Nếu chỉ sử dụng Collection thông thường.
 * Thì trong quá trình duyệt List, không thể thay đổi các thành phần trong List đó.
 */
public class CopyOnWriteArrayListExample {
    public static void main(String[] args) {
        List<String> list = new CopyOnWriteArrayList<>();
//        List<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");

        for (String s : list) {
            System.out.println(s);
            list.add("C");
            list.add("D");
            list.remove("A");
        }

        System.out.println("Final list: " + list);
    }
}

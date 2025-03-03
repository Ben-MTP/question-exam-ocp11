package com.core.Q53;

import java.util.ArrayList;
import java.util.List;

/**
 * @author manhkm
 * @created 13/2/2025
 * @project question-exam
 * @description:
 */
public class Q53RawTypeExample {
    public static void main(String[] args) {
        // Thực thi method rawTypeMethod mà không phải static <calling> static method:
        Q53RawTypeExample instance = new Q53RawTypeExample();
        instance.rawTypeMethod();
    }

    @SuppressWarnings("rawtypes")   // Bỏ cảnh báo raw type:
    public void rawTypeMethod() {
        // Cảnh báo raw type (không có generic)
        // Raw use of parameterized class 'ArrayList'
        List list = new ArrayList();

        list.add("Khong");
        list.add("Minh");
        list.add("Manh");

        System.out.println(list.get(0) + "-" + list.get(1) + "-" + list.get(2));
    }
}

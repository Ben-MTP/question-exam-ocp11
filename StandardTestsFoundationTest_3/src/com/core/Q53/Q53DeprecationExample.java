package com.core.Q53;

import java.util.ArrayList;
import java.util.List;

/**
 * @author manhkm
 * @created 13/2/2025
 * @project question-exam
 * @description: Không còn cảnh báo deprecated và unchecked conversion!
 */
public class Q53DeprecationExample {
    public static void main(String[] args) {
        Q53DeprecationExample instance = new Q53DeprecationExample();
        instance.useDeprecated();
    }

    @SuppressWarnings({"deprecation", "unchecked"})
    public void useDeprecated() {
        Q53OldClass obj = new Q53OldClass();

        // Cảnh báo sử dụng phương thức đã bị deprecated
        obj.oldMethod();

        // Cảnh báo unchecked (không có generic)
        List list = new ArrayList();
        list.add("Khong");
        list.add("Minh");
        list.add("Manh");

        System.out.println(list);
    }
}

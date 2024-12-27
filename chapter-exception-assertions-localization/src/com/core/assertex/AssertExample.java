package com.core.assertex;

import java.text.MessageFormat;

/**
 * @author manhkm
 * @created 27/12/2024
 * @project question-exam
 * @description:
 */
public class AssertExample {
    public static void main(String[] args) {
        int w = -1;
        int h = 30;
        String pattern = "Area of ({0}, {1}) is {2}";
        System.out.println(MessageFormat.format(pattern, w, h, area(w, h)));

    }

    public static int area(int w, int h) {
        assert w > 0 && h > 0 : "Đầu vào không hợp lệ";
        return w * h;
    }
}

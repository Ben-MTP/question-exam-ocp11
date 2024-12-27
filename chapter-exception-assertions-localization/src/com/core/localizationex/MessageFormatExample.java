package com.core.localizationex;

import java.text.MessageFormat;

/**
 * @author manhkm
 * @created 27/12/2024
 * @project question-exam
 * @description:
 */
public class MessageFormatExample {
    public static void main(String[] args) {
        String pattern = "Hello {0}, today is {1}....";
        Object[] params = {"John", "Monday"};
        System.out.println(MessageFormat.format(pattern, params));
    }
}

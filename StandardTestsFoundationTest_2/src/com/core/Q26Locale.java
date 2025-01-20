package com.core;

import java.util.Locale;

/**
 * @author manhkm
 * @created 20/1/2025
 * @project question-exam
 * @description:
 */
public class Q26Locale {
    public static void main(String[] args) {
        // Tạo Locale cho tiếng Anh, Mỹ:
//        Locale locale = new Locale("en", "US");
        Locale locale = new Locale("vi", "VN");

        // In ra thông tin của Locale:
        System.out.println("Language: " + locale.getLanguage());
        System.out.println("Country: " + locale.getCountry());
    }
}

package com.core.localizationex;

import java.util.Locale;

/**
 * @author manhkm
 * @created 27/12/2024
 * @project question-exam
 * @description:
 */
public class LocaleExample {
    public static void main(String[] args) {
        Locale locale = new Locale("fr", "CA");
        System.out.println(locale.getDisplayLanguage());
        System.out.println(locale.getDisplayCountry());
    }
}

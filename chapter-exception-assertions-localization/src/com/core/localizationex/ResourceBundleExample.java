package com.core.localizationex;

import java.util.Locale;
import java.util.ResourceBundle;

/**
 * @author manhkm
 * @created 27/12/2024
 * @project question-exam
 * @description:
 */
public class ResourceBundleExample {
    public static void main(String[] args) {
        Locale locale = new Locale("fr", "CA");
        ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);
        System.out.println(bundle.getString("greeting"));
    }
}

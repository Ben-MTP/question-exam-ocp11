package com.core.localizationex;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * @author manhkm
 * @created 27/12/2024
 * @project question-exam
 * @description:
 */
public class NumberFormatExample {
    public static void main(String[] args) {
        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.US);
        System.out.println(currencyFormatter.format(1234567890.888));
    }
}

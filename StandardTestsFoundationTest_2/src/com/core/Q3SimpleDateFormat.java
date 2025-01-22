package com.core;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * @author manhkm
 * @created 22/1/2025
 * @project question-exam
 * @description:
 */
public class Q3SimpleDateFormat {
    public static void main(String[] args) {
        SimpleDateFormat sdf = new SimpleDateFormat("MMMM", Locale.US);
//        SimpleDateFormat sdf = new SimpleDateFormat("MM", Locale.US);
//        SimpleDateFormat sdf = new SimpleDateFormat("M*", Locale.US);
//        SimpleDateFormat sdf = new SimpleDateFormat("mmm", Locale.US);
        System.out.println(sdf.format(new Date()));
    }
}

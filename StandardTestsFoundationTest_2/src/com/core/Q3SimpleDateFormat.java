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

        /** Print short name of the month **/
        SimpleDateFormat sdf = new SimpleDateFormat("M*", Locale.US);

        /** Print number of the month with pre-fix 0 | 02...12 **/
//        SimpleDateFormat sdf = new SimpleDateFormat("MM", Locale.US);

        /** Print short number of the month **/
//        SimpleDateFormat sdf = new SimpleDateFormat("M", Locale.US);

        /** Full name of the month **/
//        SimpleDateFormat sdf = new SimpleDateFormat("MMMM", Locale.US);
//        SimpleDateFormat sdf = new SimpleDateFormat("MM", Locale.US);
//        SimpleDateFormat sdf = new SimpleDateFormat("M*", Locale.US);
//        SimpleDateFormat sdf = new SimpleDateFormat("mmm", Locale.US);
        System.out.println(sdf.format(new Date()));
    }
}

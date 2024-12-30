package com.core.localizationex;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;

/**
 * @author manhkm
 * @created 30/12/2024
 * @project question-exam
 * @description:
 */
public class FormattingDatesAndTimes {
    public static void main(String[] args) {

        LocalDate date = LocalDate.of(2024, Month.DECEMBER, 30);
        LocalTime time = LocalTime.of(11, 12, 30);
        LocalDateTime dt = LocalDateTime.of(date, time);


        var f = DateTimeFormatter.ofPattern("MMMM dd, yyyy 'at' hh:mm");
        System.out.println(dt.format(f));
    }
}

package com.core.localizationex;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @author manhkm
 * @created 27/12/2024
 * @project question-exam
 * @description:
 */
public class DateTimeFormatterExample {
    public static void main(String[] args) {
        while (true) {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
            System.out.println(now.format(formatter));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

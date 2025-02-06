package com.core;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * @author manhkm
 * @created 6/2/2025
 * @project question-exam
 * @description:
 *
 *
 */
public class Q21JavaTimeApi {
    public static void main(String[] args) {
        LocalDate d = LocalDate.of(2025, 02, 06);
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyy MMM dd");

        // In ra thông tin hiển thị theo format:
        System.out.println(d.format(df));
    }
}

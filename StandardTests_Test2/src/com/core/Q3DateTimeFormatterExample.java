package com.core;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class Q3DateTimeFormatterExample {
    public static void main(String[] args) {

        DateTimeFormatter sdf = DateTimeFormatter.ofPattern("dd/MM/yy HH:mm:ss");
        System.out.println(sdf.format(LocalDateTime.now()));

        LocalDateTime tempTime = LocalDateTime.of(2025, 2, 21, 15, 30, 45);
        DateTimeFormatter formatter24 = DateTimeFormatter.ofPattern("dd/MM/yy HH:mm:ss");

        // Nếu dùng hh mà không có a, Java vẫn hiển thị ở dạng 12h nhưng không phân biệt được sáng hay chiều.
        DateTimeFormatter formatter12 = DateTimeFormatter.ofPattern("dd/MM/yy hh:mm:ss a");     // Ký tự a chỉ AM or PM

        System.out.println("Format 24h: " + tempTime.format(formatter24));
        System.out.println("Format 12h: " + tempTime.format(formatter12));

    }
}

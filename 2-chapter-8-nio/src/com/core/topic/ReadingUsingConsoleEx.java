package com.core.topic;

import java.io.Console;
import java.text.MessageFormat;
import java.util.Scanner;

/**
 * @author manhkm
 * @created 13/1/2025
 * @project question-exam
 * @description:
 */
public class ReadingUsingConsoleEx {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your username: ");
        String username = scanner.nextLine();

        System.out.print("Enter your password: ");
        char[] password = scanner.nextLine().toCharArray();

        System.out.println(MessageFormat.format("Welcome, {0} with hash-password: {1}!", username, password));
    }
}

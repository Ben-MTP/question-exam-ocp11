package com.core.customexception;

/**
 * @author manhkm
 * @created 27/12/2024
 * @project question-exam
 * @description:
 */
public class CustomExceptionExample {
    public static void main(String[] args) {
        try {
            validateInput(-1);
        } catch (InvalidInputException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }

    private static void validateInput(int number) throws InvalidInputException {
        if (number < 0) {
            throw new InvalidInputException("Input cannot be negative!");
        }
    }
}

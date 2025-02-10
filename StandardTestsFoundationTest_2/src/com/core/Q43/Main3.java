package com.core.Q43;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description:
 */
public class Main3 {
    public static void main(String[] args) {
        Animal dog = new Animal() {

            {
                System.out.println("Instance block in anonymous class.");
            }

            @Override
            void makeSound() {
                System.out.println("Woof woof...");
            }
        };

        dog.makeSound();
    }
}

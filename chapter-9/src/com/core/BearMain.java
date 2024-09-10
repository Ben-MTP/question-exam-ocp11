package com.core;

/**
 * @author manhkm
 * @created 9/4/2024
 * @project question-exam
 * @description:
 */
public class BearMain {
    public static void main(String[] args) {

        Herbivore herbivore = new Bear();
        herbivore.eatPlants();

        Omnivore omnivore = new Bear();
        omnivore.eatPlants();
    }
}

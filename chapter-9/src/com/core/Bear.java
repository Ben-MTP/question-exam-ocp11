package com.core;

/**
 * @author manhkm
 * @created 9/4/2024
 * @project question-exam
 * @description:
 */
public class Bear implements Herbivore, Omnivore{
    @Override
    public void eatPlants() {
        System.out.println("Bear execute eatPlants");
    }

    @Override
    public void eatMeat() {
        System.out.println("Bear execute eatMeat");
    }
}

package com.core;

/**
 * @author manhkm
 * @created 10/21/2024
 * @project question-exam
 * @description:
 */
public class Application {
    public static void main(String[] args) {
        BaseInterface vehicle = new Car();

        vehicle.run(4);

        vehicle.run(8);

        vehicle.run(10);

        BaseInterface.isValid(true);
    }
}

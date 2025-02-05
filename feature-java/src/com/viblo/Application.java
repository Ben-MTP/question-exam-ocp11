package com.viblo;

/**
 * @author manhkm
 * @created 5/2/2025
 * @project question-exam
 * @description:
 */
public class Application {
    public static void main(String[] args) {
        // Định nghĩa flyable:
        Flyable chickenFlyable = new Chicken();

        // Cách 2: Sử dụng Anonymous class để định nghĩa:
        Flyable chickenAnonymous = new Flyable() {
            @Override
            public void fly() {
                System.out.println("Chicken is flying anonymous...");
            }
        };

        // Cách 3: Định nghĩa với lambda:
        Flyable chickenLambda = () -> {
            System.out.println("Chicken is flying lambda...");
        };


        // Định nghĩa service sử dụng flyable:
        FlyableService service = new FlyableService();

        service.tryFlying(chickenFlyable);

        service.tryFlying(chickenAnonymous);

        service.tryFlying(chickenLambda);

        // Cách 4: Sử dụng rút gọn hơn nữa: Reference method
        service.tryFlying(() -> System.out.println("Chicken is flying shorted..."));

        // Cách 5: Call từ một dạng reference method:
        service.tryFlying(Airport::takeOffAPlane);

        service.tryFlying(Airport::planeLanding);
    }
}

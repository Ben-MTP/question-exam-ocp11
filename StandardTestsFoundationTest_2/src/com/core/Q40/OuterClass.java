package com.core.Q40;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description: Thực hiện khai báo, triển khai Inner class theo cách thông thường.
 *
 * Inner class được khai báo bên trong OuterClass.
 * Trong OuterClass có một phương thức display() --> thực hiện in thông tin ra ngoài màn hình
 * --> Nó call đến instance của InnerClass -> từ đó thực hiện nghiệp vụ con bên trong.
 *
 * Trong main --> initial instance of OuterClass -> rồi gọi method display
 */
public class OuterClass {

    private class InnerClass {

        public InnerClass() {
            System.out.println("1. Calling default constructor of InnerClass");
        }

        public void display() {
            System.out.println("2. Calling method display() of InnerClass");
        }
    }

    public void useInnerClass() {
        InnerClass inner = new InnerClass();
        inner.display();
    }

    public static void main(String[] args) {
        OuterClass outer = new OuterClass();
        outer.useInnerClass();
    }
}

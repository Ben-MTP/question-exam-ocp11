package com.core;

/**
 * @author manhkm
 * @created 24/2/2025
 * @project question-exam
 * @description:
 */
public class Q40ChangeTest {
    private int myValue = 0;

    public void showOne(int myValue) {
        myValue = myValue;
    }

    public void showTwo(int myValue){
        this.myValue = myValue;
    }

    public static void main(String[] args) {
        var ct = new Q40ChangeTest();
        ct.showOne(200);
        System.out.println(ct.myValue);

        ct.showTwo(100);
        System.out.println(ct.myValue);
    }
}

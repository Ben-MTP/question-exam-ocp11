package com.core.Q52;

/**
 * @author manhkm
 * @created 21/1/2025
 * @project question-exam
 * @description: Anonymous Inner class mặc định kế thừa từ Object
 */
public class ObjectTest {
    public static void main(String[] args) {
        // Anonymous inner class kế thừa từ Object:
        Object obj = new Object(){
            @Override
            public String toString() {
                return "Anonymous inner class extending Object...";
            }
        };

        System.out.println(obj);
    }
}

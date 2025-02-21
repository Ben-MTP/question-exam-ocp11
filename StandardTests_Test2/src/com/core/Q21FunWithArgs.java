package com.core;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class Q21FunWithArgs {
    public static void main(String[][] args) {
        System.out.println(args[0][1]);

    }

    public static void main(String[] args) {
        var fwa = new Q21FunWithArgs();
        String[][] newargs = {args};
        fwa.main(newargs);
    }
}

package com.core;

/**
 * @author manhkm
 * @created 19/3/2025
 * @project StandardTests_Test4
 * @description:
 */
public class Q10CharacterArrayEx {
    public static void main(String[] args) {
        var ca = new char[]{'a', 'b', 'c', 'd'};
        var i = 0;
        char exp1 = 'c'|'d';
        for(var c : ca) {
            switch (c) {
                case 'a': i++;
                case 'b': ++i;
                case 'c'|'d': i++;
            }
        }

        System.out.println("i = " + i);
    }
}

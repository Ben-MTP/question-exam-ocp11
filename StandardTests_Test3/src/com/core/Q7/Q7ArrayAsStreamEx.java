package com.core.Q7;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author manhkm
 * @created 15/4/2025
 * @project StandardTests_Test3
 * @description:
 */
public class Q7ArrayAsStreamEx {
    public static void main(String[] args) {

        List<String> letters = Arrays.asList("j", "a", "v", "a");
//        String word = codingSomeThing1(letters);
        String word = codingSomeThing2(letters);
        System.out.println(word);
    }

    private static String codingSomeThing2(List<String> letters) {
        return letters.stream().collect(Collectors.joining());
    }

    private static String codingSomeThing1(List<String> letters) {
        return letters.stream().reduce("", (a, b) -> a.concat(b));
    }
}

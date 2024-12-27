package com.core.finalex;

/**
 * @author manhkm
 * @created 12/4/2024
 * @project java-feature
 * @description:
 */
public class StringBuilderFinal {
    public static void main(String[] args) {

        final StringBuilder cobra = new StringBuilder();
        cobra.append("Hello");
        cobra.append(" - ");
        cobra.append("World");

        System.out.println(cobra.toString());
    }
}

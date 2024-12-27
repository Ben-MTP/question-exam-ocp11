package com.core.collection;

import java.util.ArrayList;
import java.util.Collection;

/**
 * @author manhkm
 * @created 16/12/2024
 * @project java-feature
 * @description:
 */
public class ListCollectionExam {

    public static void main(String[] args) {

        Collection<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("B");
        list.add("B");

        System.out.println(list);

        System.out.println(list.remove("B"));
        System.out.println(list);

        list.remove(1000);

    }
}

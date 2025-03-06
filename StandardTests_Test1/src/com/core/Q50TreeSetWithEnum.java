package com.core;

import java.util.TreeSet;

/**
 * @author manhkm
 * @created 6/3/2025
 * @project StandardTests_Test1
 * @description:
 */
public class Q50TreeSetWithEnum {
    enum Title {

        MR("Mr"), MANHKM("Manhkm"), MS1("Ms."), MS2("Ms."), MS3("Ms."), MS4("Ms."), MS5("Ms.");

        private String title;

        private Title(String s) {
            this.title = s;
        }
    }

    public static void main(String[] args) {
        var ts = new TreeSet<Title>();

        ts.add(Title.MS5);
        ts.add(Title.MS4);
        ts.add(Title.MS3);
        ts.add(Title.MS2);
        ts.add(Title.MS1);
        ts.add(Title.MR);
        ts.add(Title.MANHKM);

        // Duyệt phần tử trong TreeSet:
        for (Title t : ts) {
            System.out.println(t);
        }
    }
}

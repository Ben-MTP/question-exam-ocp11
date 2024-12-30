package com.core.formatmessage;

import java.util.Properties;

/**
 * @author manhkm
 * @created 30/12/2024
 * @project question-exam
 * @description:
 */
public class ZooOptions {
    public static void main(String[] args) {
        var props = new Properties();
        props.setProperty("name", "Khong Minh Manh");
        props.setProperty("age", "18+");
        props.setProperty("address", "Thai Binh");

        props.put("tigerAge", "4");
        props.put("lionAge", 5);

        System.out.println(props);

        System.out.println(props.getProperty("tigerAge"));
        System.out.println(props.getProperty("lionAge"));
    }
}
